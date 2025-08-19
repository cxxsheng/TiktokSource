package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.challenge.lynx.DefaultBulletContainer;
import com.ss.android.ugc.aweme.challenge.ui.viewholder.AbsChallengeViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333320kgx extends AbsChallengeViewHolder implements InterfaceC1329980kbZ {
    public static final /* synthetic */ int d = 0;
    public final Lazy c;

    @Override // X.InterfaceC1329980kbZ
    public final void onViewRecycled() throws JSONException {
        DefaultBulletContainer defaultBulletContainer = (DefaultBulletContainer) this.c.getValue();
        if (defaultBulletContainer != null) {
            Object obj = defaultBulletContainer.f;
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");
            if (obj != null && obj.getClass().isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("onEnterBackground", new Class[0]), obj, new Object[0]);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "recycled");
            defaultBulletContainer.LJJIJIL("pageScroll", jSONObject);
        }
    }

    @Override // X.InterfaceC1329980kbZ
    public final void onViewAttachedToWindow(View view) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        DefaultBulletContainer defaultBulletContainer = (DefaultBulletContainer) this.c.getValue();
        if (defaultBulletContainer != null) {
            defaultBulletContainer.onViewAttachedToWindow(view);
        }
    }

    @Override // X.InterfaceC1329980kbZ
    public final void onViewDetachedFromWindow(View view) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        DefaultBulletContainer defaultBulletContainer = (DefaultBulletContainer) this.c.getValue();
        if (defaultBulletContainer != null) {
            defaultBulletContainer.onViewDetachedFromWindow(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1333320kgx(C0LYE itemView, RecyclerView recyclerView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(itemView, recyclerView, 17));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    @Override // X.InterfaceC1329980kbZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJI(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r23, int r24, com.ss.android.ugc.aweme.feed.model.LogPbBean r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1333320kgx.LLJJI(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, int, com.ss.android.ugc.aweme.feed.model.LogPbBean):void");
    }
}
