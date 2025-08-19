package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.amap.api.maps2d.model.TileProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes41.dex */
public class bw extends bj<ArrayList<bs>, ArrayList<bs>> {
    public an f;
    public TileProvider g;

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> g() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.mapcore2d.bj
    public byte[] b() {
        TileProvider tileProvider = this.g;
        if (tileProvider != null) {
            return tileProvider.getTile(((bs) ((ArrayList) this.b).get(0)).b, ((bs) ((ArrayList) this.b).get(0)).c, ((bs) ((ArrayList) this.b).get(0)).d).data;
        }
        return super.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.mapcore2d.bj
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public ArrayList<bs> d() {
        ArrayList<bs> arrayList = new ArrayList<>();
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            arrayList.add(new bs((bs) it.next()));
        }
        return arrayList;
    }

    @Override // com.amap.api.mapcore2d.ew
    public Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("User-Agent", "AMAP_SDK_Android_2DMap_6.0.0");
        map.put("Accept-Encoding", "gzip");
        map.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "6.0.0", "2dmap"));
        map.put("X-INFO", ct.a(ar.a));
        map.put("key", cq.f(ar.a));
        map.put("logversion", "2.1");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.mapcore2d.ew
    public String h() {
        int i = ((bs) ((ArrayList) this.b).get(0)).b;
        int i2 = ((bs) ((ArrayList) this.b).get(0)).c;
        int i3 = ((bs) ((ArrayList) this.b).get(0)).d;
        if (q.i == 0 && i3 > 9 && !cl.a(i, i2, i3)) {
            return String.format(Locale.US, ax.a().d(), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
        }
        int iPow = (int) Math.pow(2.0d, ((bs) ((ArrayList) this.b).get(0)).d);
        int i4 = ((bs) ((ArrayList) this.b).get(0)).b;
        if (i4 >= iPow) {
            i4 -= iPow;
        } else if (i4 < 0) {
            i4 += iPow;
        }
        String strA = this.f.j.a(i4, i2, i3);
        if (TextUtils.isEmpty(q.h)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strA);
            sb.append(a(strA));
            strA = StringBuilderCache.release(sb);
        }
        ((bs) ((ArrayList) this.b).get(0)).b();
        return strA;
    }

    public void a(an anVar) {
        this.f = anVar;
    }

    private byte[] a(Bitmap bitmap) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            cm.a(th, "TileServerHandler", "Bitmap2Bytes");
            return null;
        }
    }

    public String a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (!TextUtils.isEmpty(str) && !str.startsWith(ax.a().c())) {
            stringBuffer.append("&key=");
            stringBuffer.append(cq.f(ar.a));
        }
        stringBuffer.append("&channel=amapapi");
        return stringBuffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.mapcore2d.bj
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ArrayList<bs> a(byte[] bArr) {
        int i;
        T t2 = this.b;
        ArrayList<bs> arrayList = null;
        if (t2 != 0 && bArr != null) {
            try {
                int size = ((ArrayList) t2).size();
                for (int i2 = 0; i2 < size; i2++) {
                    bs bsVar = (bs) ((ArrayList) this.b).get(i2);
                    if (a(bArr, bsVar) < 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        bs bsVar2 = new bs(bsVar);
                        if (this.f.h && (i = bsVar2.d) > 9 && !cl.a(bsVar2.b, bsVar2.c, i)) {
                            bsVar2.i = true;
                        }
                        arrayList.add(bsVar2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    public bw(ArrayList<bs> arrayList, TileProvider tileProvider) {
        super(arrayList);
        this.g = tileProvider;
        a(cy.a(ar.a));
        a(5000);
        b(50000);
    }

    public int a(byte[] bArr, bs bsVar) {
        an anVar;
        int i = -1;
        if (bsVar == null || bArr == null || (anVar = this.f) == null || anVar.n == null) {
            return -1;
        }
        try {
            int iA = anVar.n.a(null, bArr, false, null, bsVar.c());
            if (iA < 0) {
                return -1;
            }
            try {
                a(bsVar, iA);
                an anVar2 = this.f;
                if (anVar2 != null && anVar2.f) {
                    byte[] bArrA = a(anVar2.n.a(iA));
                    an anVar3 = this.f;
                    if (anVar3 != null && anVar3.o != null) {
                        anVar3.o.a(bArrA, bsVar);
                        return iA;
                    }
                }
                return iA;
            } catch (Throwable th) {
                th = th;
                i = iA;
                cm.a(th, "TileServerHandler", "saveImgToMemory");
                return i;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void a(bs bsVar, int i) {
        an anVar;
        bn<bs> bnVar;
        bs bsVar2;
        if (bsVar != null && i >= 0 && (anVar = this.f) != null && (bnVar = anVar.p) != null) {
            synchronized (anVar) {
                int size = bnVar.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (i2 < bnVar.size() && (bsVar2 = bnVar.get(i2)) != null && bsVar2.equals(bsVar)) {
                            bsVar2.h = i;
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                }
            }
        }
    }
}
