package X;

import Y.ACListenerS21S0300000_20;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolder;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WYH extends DanmakuListItemViewHolder {
    public DuxPopover j;

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolder
    public final int j2() {
        return R.color.__res_0x7f060097;
    }

    public C0WYH() {
        super(R.layout.__res_0x7f0d1143);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolder
    public final int h2(boolean z) {
        if (z) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Integer.valueOf(R.color.__res_0x7f060156);
            }
            return ((Number) callScope.getCallResult().value).intValue();
        }
        return R.color.__res_0x7f060097;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolder
    public final void o2(DanmakuStruct item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.o2(item, i);
        k2().setText(item.getText());
        EmojiViewHelper.checkEmoji(k2());
        View view = (View) this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-mContentContainer>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS21S0300000_20(view, this, item, 19));
    }
}
