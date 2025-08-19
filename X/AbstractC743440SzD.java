package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC743440SzD implements InterfaceC741650SwK {
    public FrameLayout a;
    public C0SEV b;
    public Rect c;
    public int d;
    public int e;
    public C742870SyI f;
    public InterfaceC743720Szf h;
    public C743860Szt i;
    public Context k;
    public final List<C742870SyI> g = new ArrayList();
    public boolean j = true;
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();

    public abstract boolean LIZIZ(C742870SyI c742870SyI);

    public final void LIZ() {
        ViewParent parent;
        FrameLayout frameLayout = this.a;
        if (frameLayout != null && this.f != null && this.i != null) {
            Intrinsics.checkNotNull(frameLayout);
            if (frameLayout.getChildCount() > 1) {
                FrameLayout frameLayout2 = this.a;
                Intrinsics.checkNotNull(frameLayout2);
                FrameLayout frameLayout3 = this.a;
                Intrinsics.checkNotNull(frameLayout3);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout2, frameLayout3.getChildCount() - 1) != this.f) {
                    FrameLayout frameLayout4 = this.a;
                    Intrinsics.checkNotNull(frameLayout4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout4, this.f);
                    FrameLayout frameLayout5 = this.a;
                    Intrinsics.checkNotNull(frameLayout5);
                    frameLayout5.addView(this.f);
                }
            }
            if (((ArrayList) this.g).size() > 1) {
                Object obj = ((ArrayList) this.g).get(0);
                C742870SyI c742870SyI = this.f;
                if (obj != c742870SyI) {
                    ((ArrayList) this.g).remove(c742870SyI);
                    ((ArrayList) this.g).add(0, this.f);
                }
            }
            C743860Szt c743860Szt = this.i;
            if (c743860Szt != null) {
                parent = c743860Szt.getParent();
            } else {
                parent = null;
            }
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.i);
            viewGroup.addView(this.i);
            if (((ArrayList) this.g).size() > 0) {
                ((ArrayList) this.g).get(0);
            }
        }
    }

    @Override // X.InterfaceC741650SwK
    public final boolean sP(RectF videoRect, InfoStickerModel infoStickerModel) {
        Intrinsics.checkNotNullParameter(videoRect, "videoRect");
        if (Lists.isEmpty(this.g)) {
            return false;
        }
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            C742870SyI c742870SyI = (C742870SyI) it.next();
            Intrinsics.checkNotNull(c742870SyI);
            RectF rectFLIZJ = C726660SVp.LIZJ(c742870SyI.getFourAnglePoint());
            Intrinsics.checkNotNullExpressionValue(rectFLIZJ, "getMinRect(...)");
            if (rectFLIZJ.top < videoRect.top || rectFLIZJ.bottom > videoRect.bottom) {
                return true;
            }
        }
        return false;
    }
}
