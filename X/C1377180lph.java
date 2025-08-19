package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceNotice;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0lph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377180lph implements InterfaceC1377140lpd, ByteXGenericLifecycleObserver {
    public boolean a;
    public Face2FaceNotice b;
    public final Set<Face2FaceNotice> c = new LinkedHashSet();
    public final C1377230lpm d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.c.clear();
    }

    public final void LIZIZ() {
        this.a = false;
        this.b = null;
        LIZ();
    }

    public final void LIZ() {
        InterfaceC1377240lpn interfaceC1377240lpn;
        if (!this.c.isEmpty() && !this.a) {
            Face2FaceNotice next = this.c.iterator().next();
            this.b = next;
            this.c.remove(next);
            C1377230lpm c1377230lpm = this.d;
            Face2FaceNotice face2FaceNotice = this.b;
            c1377230lpm.getClass();
            int i = face2FaceNotice.subType;
            if (i == 11) {
                interfaceC1377240lpn = new InterfaceC1377240lpn() { // from class: X.0lpl
                    @Override // X.InterfaceC1377240lpn
                    public final void LIZ(Face2FaceNotice face2FaceNotice2, InterfaceC1377140lpd interfaceC1377140lpd) {
                    }
                };
            } else if (i == 13) {
                interfaceC1377240lpn = new InterfaceC1377240lpn() { // from class: X.0lpi
                    @Override // X.InterfaceC1377240lpn
                    public final void LIZ(Face2FaceNotice face2FaceNotice2, InterfaceC1377140lpd interfaceC1377140lpd) {
                        String str = face2FaceNotice2.getFroInviteUser().nickName;
                        if (!TextUtils.isEmpty(str) && str.length() > 5) {
                            String strSubstring = TextUtils.substring(str, 0, 5);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strSubstring);
                            sb.append("...");
                            StringBuilderCache.release(sb);
                        }
                    }
                };
            } else if (i == 12) {
                final C1377180lph c1377180lph = c1377230lpm.LIZ;
                interfaceC1377240lpn = new InterfaceC1377240lpn(c1377180lph) { // from class: X.0lpg
                    public final C1377180lph LIZ;

                    {
                        this.LIZ = c1377180lph;
                    }

                    @Override // X.InterfaceC1377240lpn
                    public final void LIZ(Face2FaceNotice face2FaceNotice2, InterfaceC1377140lpd interfaceC1377140lpd) {
                        interfaceC1377140lpd.getClass();
                        C1377180lph c1377180lph2 = this.LIZ;
                        String str = face2FaceNotice2.getFroInviteUser().uId;
                        if (!CollectionUtils.isEmpty(c1377180lph2.c)) {
                            Iterator<Face2FaceNotice> it = c1377180lph2.c.iterator();
                            while (it.hasNext()) {
                                if (TextUtils.equals(str, it.next().getFroInviteUser().uId)) {
                                    it.remove();
                                }
                            }
                        }
                        ((C1377180lph) interfaceC1377140lpd).LIZIZ();
                    }
                };
            } else if (i != 14 && i != 16) {
                interfaceC1377240lpn = new InterfaceC1377240lpn() { // from class: X.0lpj
                    @Override // X.InterfaceC1377240lpn
                    public final void LIZ(Face2FaceNotice face2FaceNotice2, InterfaceC1377140lpd interfaceC1377140lpd) {
                        interfaceC1377140lpd.getClass();
                        ((C1377180lph) interfaceC1377140lpd).LIZIZ();
                    }
                };
            } else {
                interfaceC1377240lpn = new InterfaceC1377240lpn() { // from class: X.0lpk
                    @Override // X.InterfaceC1377240lpn
                    public final void LIZ(Face2FaceNotice face2FaceNotice2, InterfaceC1377140lpd interfaceC1377140lpd) {
                        interfaceC1377140lpd.getClass();
                        C1377160lpf.LIZJ(face2FaceNotice2, interfaceC1377140lpd);
                    }
                };
            }
            this.a = true;
            interfaceC1377240lpn.LIZ(this.b, this);
        }
    }

    public C1377180lph(FragmentActivity fragmentActivity) {
        this.d = new C1377230lpm(fragmentActivity, this);
        fragmentActivity.getLifecycle().addObserver(this);
    }
}
