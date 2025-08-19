package com.bytedance.android.live.broadcast.dialog;

import X.C0B46;
import X.C0BZ0;
import X.C1621630sBy;
import X.C189H;
import X.C2359291HGy;
import X.InterfaceC212643183i;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AnnounceSequenceTipDialog extends AnnounceBaseDialog {
    public static final C0BZ0 Companion = new C0BZ0();
    public static final String TAG = "AnnounceSequenceTipDialog";
    public Button actionBtn;
    public ImageView closeBtn;
    public HSImageView dividerImg;
    public Button laterBtn;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int closeButtonVisible = 8;
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;
    public final int backIvVisible = 8;
    public final int titleLayoutVisible = 8;
    public final Drawable background = C1621630sBy.LJIIJJI(R.color.__res_0x7f061c7f);

    @JvmStatic
    public static final void open(C0B46 c0b46) {
        Companion.getClass();
        C0BZ0.LIZ(c0b46);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        return "";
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
    public Drawable getBackground() {
        return this.background;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getTitleLayoutVisible() {
        return this.titleLayoutVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        Button button;
        Button button2;
        ImageView imageView;
        View contentView = getContentView();
        HSImageView hSImageView = null;
        if (contentView != null) {
            button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._3vd_res_0x7f0ac1bd);
        } else {
            button = null;
        }
        this.laterBtn = button;
        View contentView2 = getContentView();
        if (contentView2 != null) {
            button2 = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.sm);
        } else {
            button2 = null;
        }
        this.actionBtn = button2;
        View contentView3 = getContentView();
        if (contentView3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView3, R.id.mrd);
        } else {
            imageView = null;
        }
        this.closeBtn = imageView;
        View contentView4 = getContentView();
        if (contentView4 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView4, R.id.nq__res_0x7f0a5c30);
        }
        this.dividerImg = hSImageView;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Uri uriFromDrawableRes = getUriFromDrawableRes(contextRequireContext, R.raw.announce_sequence_tip);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriFromDrawableRes);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        HSImageView hSImageView2 = this.dividerImg;
        if (hSImageView2 != null) {
            hSImageView2.setController(abstractDraweeControllerBuild);
        }
        Button button3 = this.laterBtn;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS43S0100000_6(this, 52));
        }
        ImageView imageView2 = this.closeBtn;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS43S0100000_6(this, 53));
        }
        Button button4 = this.actionBtn;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS43S0100000_6(this, 54));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_setting_submit_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", C189H.LIZ(Integer.valueOf(getEnterFromType())))), new Object[0]);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3927, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        LiveBottomSheetDialog liveBottomSheetDialog;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_order_guide_panel_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", C189H.LIZ(Integer.valueOf(getEnterFromType()))), TuplesKt.to("enter_method", "live_cover")), new Object[0]);
        if ((dialogOnCreateDialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialogOnCreateDialog) != null) {
            liveBottomSheetDialog.setLiveBottomSheetOutsideListener(new InterfaceC212643183i() { // from class: X.0B3R
                @Override // X.InterfaceC212643183i
                public final void LIZ(boolean z) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_order_guide_panel_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from_merge", C189H.LIZ(Integer.valueOf(this.LIZ.getEnterFromType()))), TuplesKt.to("click_area", "background"), TuplesKt.to("enter_method", "live_cover")), new Object[0]);
                    this.LIZ.dismiss();
                }
            });
        }
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    public final Uri getUriFromDrawableRes(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android.resource://");
        sb.append(resources.getResourcePackageName(i));
        sb.append('/');
        sb.append(resources.getResourceTypeName(i));
        sb.append('/');
        sb.append(resources.getResourceEntryName(i));
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }
}
