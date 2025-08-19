package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.context.IContextItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0W93, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W93 {
    public final C0W8Q LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public Uri LIZLLL;
    public C0W95 LJ;
    public C0W95 LJFF;

    public C0W93(C0W8Q c0w8q) {
        this.LIZ = c0w8q;
    }

    public final void LIZ(int i, String str) {
        AbstractC822500W8f abstractC822500W8f;
        String str2;
        String str3;
        Boolean bool;
        if (str != null && str.startsWith("http") && !str.equals(this.LIZJ)) {
            this.LIZJ = str;
            try {
                Uri uri = Uri.parse(str);
                this.LIZLLL = uri;
                HashSet<C0W9C> hashSet = ((C0W92) this.LIZ).LIZ.LJFF;
                if (hashSet != null) {
                    try {
                        Iterator<C0W9C> it = hashSet.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(uri);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.webx.addr.AddressParam", "parseUriMatch", "java/lang/Exception", ProfileManager.VERSION);
                        C0H2Q.LIZ("AddressParam");
                    }
                }
                String queryParameter = this.LIZLLL.getQueryParameter("bdwk_extension");
                if (i == 0) {
                    List<C0W94> listLIZ = C0W95.LIZ(0, queryParameter);
                    if (this.LJ == null) {
                        this.LJ = new C0W95();
                    }
                    Iterator it2 = ((ArrayList) listLIZ).iterator();
                    while (it2.hasNext()) {
                        C0W94 c0w94 = (C0W94) it2.next();
                        ((HashMap) this.LJ.LIZ).put(c0w94.LIZ, c0w94);
                    }
                }
                if (this.LJ == null) {
                    C0H2Q.LIZ("AddressProcessor");
                    return;
                }
                List<C0W94> listLIZ2 = C0W95.LIZ(1, queryParameter);
                C0W95 c0w95 = this.LJFF;
                if (c0w95 == null) {
                    this.LJFF = new C0W95();
                } else {
                    ((HashMap) c0w95.LIZ).clear();
                }
                Iterator it3 = ((ArrayList) listLIZ2).iterator();
                while (it3.hasNext()) {
                    C0W94 c0w942 = (C0W94) it3.next();
                    ((HashMap) this.LJFF.LIZ).put(c0w942.LIZ, c0w942);
                }
                C0W95 c0w952 = this.LJFF;
                C0W95 c0w953 = this.LJ;
                c0w952.getClass();
                for (Map.Entry entry : ((HashMap) c0w953.LIZ).entrySet()) {
                    if (!((HashMap) c0w952.LIZ).containsKey(entry.getKey())) {
                        ((HashMap) c0w952.LIZ).put(entry.getKey(), entry.getValue());
                    }
                }
                C0W95 c0w954 = this.LJFF;
                if (c0w954 != null && !((HashMap) c0w954.LIZ).isEmpty()) {
                    Iterator<IContextItem> it4 = ((C0W92) this.LIZ).LIZJ.iterator();
                    while (it4.hasNext()) {
                        IContextItem next = it4.next();
                        if ((next instanceof AbstractC822500W8f) && (str2 = (abstractC822500W8f = (AbstractC822500W8f) next).c) != null) {
                            C0W94 c0w943 = (C0W94) ((HashMap) c0w954.LIZ).get(str2);
                            if (c0w943 != null && (str3 = c0w943.LIZIZ) != null) {
                                if (str3.equals("0") || !str3.equals(ProfileManager.VERSION)) {
                                    bool = Boolean.FALSE;
                                } else {
                                    bool = Boolean.TRUE;
                                }
                                if (bool != null) {
                                    abstractC822500W8f.d = bool.booleanValue();
                                    this.LIZIZ = true;
                                }
                            }
                            abstractC822500W8f.d = abstractC822500W8f.e;
                        }
                    }
                    return;
                }
                if (this.LIZIZ) {
                    Iterator<IContextItem> it5 = ((C0W92) this.LIZ).LIZJ.iterator();
                    while (it5.hasNext()) {
                        IContextItem next2 = it5.next();
                        if (next2 instanceof AbstractC822500W8f) {
                            AbstractC822500W8f abstractC822500W8f2 = (AbstractC822500W8f) next2;
                            if (abstractC822500W8f2.c != null) {
                                abstractC822500W8f2.d = abstractC822500W8f2.e;
                            }
                        }
                    }
                    this.LIZIZ = false;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.webx.addr.AddressProcessor", "h", "java/lang/Exception", ProfileManager.VERSION);
                C0H2Q.LIZ("AddressProcessor");
            }
        }
    }
}
