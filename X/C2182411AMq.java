package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.util.Pair;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.facebook.common.references.CloseableReference;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cut.VEMediaParserFrameProviderImpl;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.tools.CukaieManifest;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1AMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182411AMq extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public int a;
    public Context b;
    public List<Pair<String, Pair<Integer, Integer>>> d;
    public final InterfaceC2182391AMo e;
    public List<VideoSegment> g;
    public MutableLiveData<Bitmap> h;
    public MutableLiveData<Boolean> i;
    public final int j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final VideoCoverDataSource f4571m;
    public final boolean n;
    public boolean o;
    public boolean q;
    public C0S1H r;
    public final HashMap<String, Float> c = new HashMap<>();
    public List<VideoSegment> f = new ArrayList();
    public final List<Bitmap> p = new ArrayList();

    public final void LLLLIL() {
        Context activity;
        if (this.q) {
            int iLLLLJI = LLLLJI((int) this.f.get(0).c, this.f.get(0).LJI(true));
            Object systemService = this.b.getSystemService(Scene.SCENE_SERVICE);
            if (systemService instanceof Scene) {
                activity = ((Scene) systemService).getActivity();
            } else {
                activity = this.b;
            }
            MvChooseCoverBitmapCreator mvChooseCoverBitmapCreator = new MvChooseCoverBitmapCreator();
            mvChooseCoverBitmapCreator.setNeedCompileFrame(this.n);
            mvChooseCoverBitmapCreator.setImgSize(this.j, this.k);
            mvChooseCoverBitmapCreator.setFirstFrameVisibleLiveData(this.i);
            mvChooseCoverBitmapCreator.setFirstFrameBitmapLiveData(this.h);
            mvChooseCoverBitmapCreator.getBitmapList(activity, this.r, iLLLLJI, new InterfaceC1234480i7X() { // from class: X.1AMu
                @Override // X.InterfaceC1234480i7X
                public final void LIZIZ(List list) {
                    C2182411AMq c2182411AMq = this.LIZ;
                    c2182411AMq.getClass();
                    if (list != null && !list.isEmpty()) {
                        ((ArrayList) c2182411AMq.p).clear();
                        ((ArrayList) c2182411AMq.p).addAll(list);
                        c2182411AMq.notifyDataSetChanged();
                    }
                }
            });
        }
        notifyDataSetChanged();
    }

    public final void LLLLLILLIL() {
        int iLLLLJI;
        List<Pair<String, Pair<Integer, Integer>>> list = this.d;
        if (list == null) {
            this.d = new ArrayList();
        } else {
            list.clear();
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            VideoSegment videoSegment = this.f.get(i2);
            if (this.a == 1) {
                iLLLLJI = LLLLJI((int) (videoSegment.LJ() - videoSegment.LJIIIIZZ()), videoSegment.LJI(true));
            } else {
                iLLLLJI = LLLLJI((int) videoSegment.c, videoSegment.LJI(true));
            }
            Integer numValueOf = Integer.valueOf(i);
            i += iLLLLJI;
            this.d.add(Pair.create(videoSegment.LJI(true), Pair.create(numValueOf, Integer.valueOf(i - 1))));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int iLLLLJI;
        if (this.q) {
            return ((ArrayList) this.p).size();
        }
        VideoCoverDataSource videoCoverDataSource = this.f4571m;
        if (videoCoverDataSource != null) {
            return videoCoverDataSource.LIZLLL;
        }
        if (C410370FwG.LIZ(this.f)) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.a == 1) {
                iLLLLJI = LLLLJI((int) (this.f.get(i2).e - this.f.get(i2).d), this.f.get(i2).LJI(true));
            } else {
                iLLLLJI = LLLLJI((int) this.f.get(i2).c, this.f.get(i2).LJI(true));
            }
            i += iLLLLJI;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        if (viewHolder instanceof C2182431AMs) {
            CloseableReference.closeSafely(((C2182431AMs) viewHolder).b);
        }
    }

    public final void LLLLLIL(HashMap<String, Float> map) {
        for (String str : map.keySet()) {
            this.c.put(str, Float.valueOf(map.get(str).floatValue() * this.j));
        }
        InterfaceC2182391AMo interfaceC2182391AMo = this.e;
        if (interfaceC2182391AMo != null) {
            interfaceC2182391AMo.LJJIFFI();
        }
        LLLLLILLIL();
        LLLLIL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C2182431AMs(this, viewGroup);
    }

    public final void LLLLL(HashMap map, VideoSegment videoSegment) {
        ((ArrayList) this.f).clear();
        ((ArrayList) this.f).add(videoSegment);
        LLLLLIL(map);
    }

    public final int LLLLJI(int i, String str) {
        float fFloatValue;
        if (this.c.get(str) != null) {
            fFloatValue = this.c.get(str).floatValue();
            if (fFloatValue <= 0.0f) {
            }
            return (int) Math.ceil(i / fFloatValue);
        }
        fFloatValue = -1.0f;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("duration: ");
        sb.append(i);
        sb.append(" oneFrameDurMap");
        sb.append(this.c.get(str));
        sb.append(" path: ");
        sb.append(str);
        interfaceC699930RQuLJFF.w(StringBuilderCache.release(sb));
        return (int) Math.ceil(i / fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        float fMin;
        float fLJ;
        float fFloatValue;
        final int i2 = i;
        if (viewHolder instanceof C2182431AMs) {
            if (this.o) {
                int itemCount = getItemCount();
                int i3 = (itemCount - i2) - 1;
                if (i3 >= 0 && i3 < itemCount) {
                    i2 = i3;
                }
            }
            if (this.f4571m != null) {
                final C2182431AMs c2182431AMs = (C2182431AMs) viewHolder;
                c2182431AMs.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c2182431AMs.a.getLayoutParams();
                C2182411AMq c2182411AMq = c2182431AMs.c;
                marginLayoutParams.height = c2182411AMq.k;
                marginLayoutParams.width = c2182411AMq.f4571m.LJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2182431AMs.a, marginLayoutParams);
                c2182431AMs.a.setImageBitmap(null);
                c2182431AMs.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c2182431AMs.c.b.getResources(), R.color.bg_default_multi_video_cut));
                C2182411AMq c2182411AMq2 = c2182431AMs.c;
                if (c2182411AMq2.q) {
                    c2182431AMs.a.setImageBitmap((Bitmap) ((ArrayList) c2182411AMq2.p).get(i2));
                    if (i2 == c2182431AMs.c.getItemCount() - 1) {
                        c2182431AMs.h2((Bitmap) ((ArrayList) c2182431AMs.c.p).get(i2));
                        return;
                    }
                    return;
                }
                InterfaceC2182391AMo interfaceC2182391AMo = c2182411AMq2.e;
                if (interfaceC2182391AMo == null) {
                    return;
                }
                interfaceC2182391AMo.LIZJ(i2, "", 0, new InterfaceC1885990z4M() { // from class: X.1AMv
                    @Override // X.InterfaceC1885990z4M
                    public final void LIZ(CloseableReference closeableReference) {
                        C2182431AMs c2182431AMs2 = c2182431AMs;
                        boolean z = true;
                        if (i2 != c2182431AMs2.c.getItemCount() - 1) {
                            z = false;
                        }
                        c2182431AMs2.i2(closeableReference, z);
                    }
                });
                return;
            }
            final C2182431AMs c2182431AMs2 = (C2182431AMs) viewHolder;
            c2182431AMs2.c.LLLLLILLIL();
            C2182411AMq c2182411AMq3 = c2182431AMs2.c;
            for (int i4 = 0; i4 < ((ArrayList) c2182411AMq3.d).size(); i4++) {
                Pair pair = (Pair) ((Pair) ((ArrayList) c2182411AMq3.d).get(i4)).second;
                if (i2 >= ((Integer) pair.first).intValue() && i2 <= ((Integer) pair.second).intValue()) {
                    if (i4 < 0) {
                        return;
                    }
                    final Pair pair2 = (Pair) ((Pair) ((ArrayList) c2182431AMs2.c.d).get(i4)).second;
                    if (c2182431AMs2.c.a == 1) {
                        float fIntValue = i2 - ((Integer) pair2.first).intValue();
                        C2182411AMq c2182411AMq4 = c2182431AMs2.c;
                        fMin = Math.min((fIntValue * c2182411AMq4.c.get(((VideoSegment) ((ArrayList) c2182411AMq4.f).get(i4)).LJI(true)).floatValue()) + ((VideoSegment) ((ArrayList) c2182431AMs2.c.f).get(i4)).LJIIIIZZ(), ((VideoSegment) ((ArrayList) c2182431AMs2.c.f).get(i4)).LJ());
                    } else {
                        float fIntValue2 = i2 - ((Integer) pair2.first).intValue();
                        C2182411AMq c2182411AMq5 = c2182431AMs2.c;
                        fMin = Math.min(fIntValue2 * c2182411AMq5.c.get(((VideoSegment) ((ArrayList) c2182411AMq5.f).get(i4)).LJI(true)).floatValue(), ((VideoSegment) ((ArrayList) c2182431AMs2.c.f).get(i4)).c);
                    }
                    int i5 = (int) fMin;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i4);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb.append(i5);
                    final String strRelease = StringBuilderCache.release(sb);
                    c2182431AMs2.a.setTag(strRelease);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) c2182431AMs2.a.getLayoutParams();
                    C2182411AMq c2182411AMq6 = c2182431AMs2.c;
                    marginLayoutParams2.height = c2182411AMq6.k;
                    marginLayoutParams2.width = c2182411AMq6.j;
                    if (i2 == ((Integer) pair2.second).intValue()) {
                        C2182411AMq c2182411AMq7 = c2182431AMs2.c;
                        if (c2182411AMq7.a == 1) {
                            fLJ = ((VideoSegment) ((ArrayList) c2182411AMq7.f).get(i4)).LJ() - ((VideoSegment) ((ArrayList) c2182431AMs2.c.f).get(i4)).LJIIIIZZ();
                            C2182411AMq c2182411AMq8 = c2182431AMs2.c;
                            fFloatValue = c2182411AMq8.c.get(((VideoSegment) ((ArrayList) c2182411AMq8.f).get(i4)).LJI(true)).floatValue();
                        } else {
                            fLJ = ((VideoSegment) ((ArrayList) c2182411AMq7.f).get(i4)).c;
                            C2182411AMq c2182411AMq9 = c2182431AMs2.c;
                            fFloatValue = c2182411AMq9.c.get(((VideoSegment) ((ArrayList) c2182411AMq9.f).get(i4)).LJI(true)).floatValue();
                        }
                        float f = fLJ % fFloatValue;
                        C2182411AMq c2182411AMq10 = c2182431AMs2.c;
                        marginLayoutParams2.width = (int) ((f / c2182411AMq10.c.get(((VideoSegment) ((ArrayList) c2182411AMq10.f).get(i4)).LJI(true)).floatValue()) * c2182431AMs2.c.j);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2182431AMs2.a, marginLayoutParams2);
                    c2182431AMs2.a.setImageBitmap(null);
                    c2182431AMs2.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c2182431AMs2.c.b.getResources(), R.color.bg_default_multi_video_cut));
                    C2182411AMq c2182411AMq11 = c2182431AMs2.c;
                    if (c2182411AMq11.q) {
                        c2182431AMs2.a.setImageBitmap((Bitmap) ((ArrayList) c2182411AMq11.p).get(i2));
                        return;
                    }
                    final String strLJI = ((VideoSegment) ((ArrayList) c2182411AMq11.f).get(i4)).LJI(false);
                    C2182411AMq c2182411AMq12 = c2182431AMs2.c;
                    InterfaceC2182391AMo interfaceC2182391AMo2 = c2182411AMq12.e;
                    if (interfaceC2182391AMo2 == null) {
                        return;
                    }
                    String strLJI2 = ((VideoSegment) ((ArrayList) c2182411AMq12.f).get(i4)).LJI(true);
                    for (int i6 = 0; i6 < c2182431AMs2.c.g.size() && !strLJI2.equals(c2182431AMs2.c.g.get(i6).LJI(true)); i6++) {
                        c2182431AMs2.c.g.get(i6);
                    }
                    interfaceC2182391AMo2.LIZJ(i2, strLJI, i5, new InterfaceC1885990z4M() { // from class: X.1AMr
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC1885990z4M
                        public final void LIZ(CloseableReference closeableReference) {
                            C2182431AMs c2182431AMs3 = c2182431AMs2;
                            C2182431AMs c2182431AMs4 = c2182431AMs2;
                            String str = strRelease;
                            int i7 = i2;
                            Pair pair3 = pair2;
                            String str2 = strLJI;
                            c2182431AMs3.getClass();
                            ImageView imageView = c2182431AMs4.a;
                            if (imageView != null && imageView.getTag().equals(str)) {
                                c2182431AMs3.i2(closeableReference, false);
                            }
                            if (i7 == ((Integer) pair3.second).intValue()) {
                                c2182431AMs3.c.e.LIZIZ(str2);
                            }
                        }
                    });
                    return;
                }
            }
        }
    }

    public C2182411AMq(Context context, C2182441AMt c2182441AMt, ViewGroup viewGroup) {
        this.n = false;
        int[] iArr = c2182441AMt.LIZ;
        this.j = iArr[0];
        this.k = iArr[1];
        this.l = iArr[2];
        this.n = c2182441AMt.LJFF;
        List<VideoSegment> list = c2182441AMt.LIZIZ;
        HashMap<String, Float> map = c2182441AMt.LIZJ;
        int i = c2182441AMt.LIZLLL;
        this.b = context;
        this.a = i;
        for (int i2 = 0; i2 < list.size(); i2++) {
            VideoSegment videoSegment = list.get(i2);
            this.c.put(videoSegment.LJI(true), Float.valueOf(map.get(videoSegment.LJI(true)).floatValue() * this.j));
        }
        this.g = list;
        VideoCoverDataSource videoCoverDataSource = c2182441AMt.LJ;
        if (videoCoverDataSource != null) {
            this.f4571m = videoCoverDataSource;
            this.e = new C2182401AMp(videoCoverDataSource);
        } else {
            this.e = new VEMediaParserFrameProviderImpl(context, viewGroup);
        }
    }
}
