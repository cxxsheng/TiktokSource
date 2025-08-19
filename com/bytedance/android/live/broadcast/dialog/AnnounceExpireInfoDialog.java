package com.bytedance.android.live.broadcast.dialog;

import X.C212796189f;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnounceExpireInfoDialog extends AnnounceBaseDialog {
    public static final C212796189f Companion = new C212796189f();
    public static final String TAG = "AnnounceExpireInfoDialog";
    public final int backIvVisible;
    public final int closeButtonVisible = 8;
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;

    @JvmStatic
    public static final void open(Context context, int i) {
        Companion.getClass();
        C212796189f.LIZ(context, i);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        return "预告到期时间说明";
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackIvVisible() {
        return this.backIvVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackTextViewVisible() {
        return this.backTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3922, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
