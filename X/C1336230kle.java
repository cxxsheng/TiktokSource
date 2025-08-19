package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.view.GuidePopoverView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.flashmob.collect.FlashMobCollectionWrapperView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336230kle implements InterfaceC1340810kt2<C1335420kkL, FlashMobCollectionWrapperView, BaseResponse> {
    public FlashMobCollectionWrapperView a;
    public C1335420kkL b;

    @Override // X.InterfaceC1340810kt2
    public final void LIZJ(boolean z) {
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC1340810kt2
    public final void unBind() {
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZ(Object response, boolean z) {
        FlashMobInfoStruct flashMobInfoStruct;
        C1112404Gp c1112404Gp;
        Intrinsics.checkNotNullParameter(response, "response");
        if (z) {
            FlashMobCollectionWrapperView flashMobCollectionWrapperView = this.a;
            final Context context = null;
            if (flashMobCollectionWrapperView != null) {
                c1112404Gp = flashMobCollectionWrapperView.LJ;
                if (c1112404Gp != null) {
                    context = c1112404Gp.getContext();
                }
            } else {
                c1112404Gp = null;
            }
            if (context instanceof Activity) {
                GuidePopoverView guidePopoverView = new GuidePopoverView(context, null, false, 6, null);
                Activity activity = (Activity) context;
                String string = activity.getString(R.string.__res_0x7f1130be);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                guidePopoverView.setStatusText(string);
                String string2 = activity.getString(R.string.__res_0x7f1130bf);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                guidePopoverView.setGuideText(string2);
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setUseDefaultView(false);
                builder.setView(guidePopoverView);
                builder.setBgColor(C555070Lj4.LIZ(R.color.__res_0x7f0601d2));
                builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0kld
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                    public final void clickBubble() {
                        String str;
                        HashMap<String, String> map;
                        Context context2 = context;
                        C1335420kkL c1335420kkL = this.b;
                        if (c1335420kkL == null || (map = c1335420kkL.LJFF) == null || (str = map.get("enter_from")) == null) {
                            str = "";
                        }
                        C10OL.LIZ(context2, 21, str, "favourite_flash_mob_toast_landing");
                        C1335300kk9.LIZ("flash_mob_detail", "flash");
                    }
                });
                DuxPopover duxPopoverBuild = builder.build();
                int measuredWidth = duxPopoverBuild.getMeasuredWidth();
                duxPopoverBuild.show(c1112404Gp, 80, false, measuredWidth - UIUtils.dip2Px(context, 16.0f), (c1112404Gp.getMeasuredWidth() - measuredWidth) + ((int) UIUtils.dip2Px(context, 8.0f)), (int) UIUtils.dip2Px(context, 8.0f));
            }
            C1335300kk9.LIZIZ("flash_mob_detail", "flash");
        }
        C1335420kkL c1335420kkL = this.b;
        if (c1335420kkL != null && (flashMobInfoStruct = c1335420kkL.LIZ) != null) {
            EventBusWrapper.post(new C1336290klk(flashMobInfoStruct, z));
        }
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZIZ(InterfaceC1340780ksz interfaceC1340780ksz, InterfaceC1340790kt0 interfaceC1340790kt0, InterfaceC1340110kru client) {
        FlashMobCollectionWrapperView collectView = (FlashMobCollectionWrapperView) interfaceC1340780ksz;
        C1335420kkL collectData = (C1335420kkL) interfaceC1340790kt0;
        Intrinsics.checkNotNullParameter(collectView, "collectView");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = collectView;
        this.b = collectData;
    }
}
