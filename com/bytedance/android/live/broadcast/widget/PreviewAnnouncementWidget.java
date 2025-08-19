package com.bytedance.android.live.broadcast.widget;

import X.AnonymousClass1890;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1460660o0L;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C945080aal;
import X.C950560ajb;
import X.InterfaceC1488050oiW;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announce.AnnouncementTimeHelper;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

@ToolAreaItem(key = "OPEN_LIVE_NOTICE")
/* loaded from: classes25.dex */
public final class PreviewAnnouncementWidget extends AbsPreviewWidget {
    public AnnouncementViewModel p;
    public boolean q = true;
    public Disposable r;
    public AnnouncementInfo s;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLiveNoticeWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4042;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.p = null;
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void zh() {
        Observable announcementInfoListV2$default = AnnouncementApi.CC.getAnnouncementInfoListV2$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 0, 3, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.r = announcementInfoListV2$default.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 359), 181), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 360), 181));
    }

    public final void Ah() {
        Context context;
        NextLiveData<AnnouncementInfo> nextLiveData;
        AnnouncementInfo value;
        Context context2;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ServiceManager.getService(IAnnouncementService.class);
        C950560ajb c950560ajb = C950560ajb.LIZ;
        if (c950560ajb.getValue().booleanValue()) {
            Intrinsics.checkNotNull(iAnnouncementService);
            if (iAnnouncementService.enable() && (context2 = this.context) != null && this.q) {
                iAnnouncementService.openAnnouncementChooseDialogOpt(new OpenAnnounceChooseConfig(context2, OpenAnnounceBaseConfig.LIZLLL.getLiveStartPage(), new AnonymousClass1890() { // from class: X.0o0M
                    @Override // X.AnonymousClass1890
                    public final void LIZ() {
                    }

                    @Override // X.AnonymousClass1890
                    public final void LIZIZ() {
                    }

                    @Override // X.AnonymousClass1890
                    public final void LIZJ(IAnnouncementService.CloseAction closeAction) {
                        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                    }

                    @Override // X.AnonymousClass1890
                    public final void LIZLLL(Map<String, String> returnsInfo) {
                        Intrinsics.checkNotNullParameter(returnsInfo, "returnsInfo");
                    }

                    @Override // X.AnonymousClass1890
                    public final void LJ(IAnnouncementService.CloseAction closeAction) {
                        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                    }

                    @Override // X.AnonymousClass1890
                    public final void LJFF(IAnnouncementService.CloseAction closeAction) {
                        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                        if (closeAction == IAnnouncementService.CloseAction.ANNOUNCE_CHANGED) {
                            this.LIZ.zh();
                        }
                    }

                    @Override // X.AnonymousClass1890
                    public final void LJI(IAnnouncementService.CloseAction closeAction) {
                        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                        if (closeAction == IAnnouncementService.CloseAction.CHANGE_SUCCESS || closeAction == IAnnouncementService.CloseAction.CHOSEN_ANNOUNCEMENT_CHANGED) {
                            this.LIZ.zh();
                        }
                    }
                }, null, null, null, null, null, CameraPositionSearchWaitTime.DEFAULT));
                return;
            }
        }
        if (c950560ajb.getValue().booleanValue() && !this.q) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118fc6));
            return;
        }
        boolean needShowFanGroupEntry = ((IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class)).getNeedShowFanGroupEntry();
        AnnouncementViewModel announcementViewModel = this.p;
        if (announcementViewModel != null && (nextLiveData = announcementViewModel.f6226m) != null && (value = nextLiveData.getValue()) != null && value.auditStatus == 1) {
            ALogger.i("PreviewLiveNoticeWidget", "openSettingDialog: auditing,skip open");
            ToastUtil.centerToast("公告审核中，请勿重复提交");
            return;
        }
        Intrinsics.checkNotNull(iAnnouncementService);
        if (!iAnnouncementService.enable() || (context = this.context) == null) {
            return;
        }
        iAnnouncementService.openAnnouncementSettingDialogPreview(context, false, "live_start", "livepage", C1441520nVT.LJII(Jg().gl1().getValue()), false, needShowFanGroupEntry, false, false, C1441520nVT.LJFF(this.g, "live_take_page", Jg().gl1().getValue()), new InterfaceC1488050oiW() { // from class: X.0o0I
            @Override // X.InterfaceC1488050oiW
            public final void LIZ(boolean z, AnnouncementInfo announcementInfo, C182W c182w) {
            }

            @Override // X.InterfaceC1488050oiW
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1488050oiW
            public final void onDismiss() {
                AnnouncementViewModel announcementViewModel2 = this.LIZ.p;
                if (announcementViewModel2 != null) {
                    AnnouncementViewModel.al1(announcementViewModel2);
                }
            }
        });
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (!C1441540nVV.LIZIZ() && Jg().gl1().getValue() == LiveMode.MEDIA) {
            dc();
        }
        if (C950560ajb.LIZ.getValue().booleanValue()) {
            IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 282));
            zh();
        } else {
            AnnouncementViewModel announcementViewModelLIZ = C1460660o0L.LIZ(this.context);
            if (announcementViewModelLIZ != null) {
                if (C1441540nVV.LIZIZ()) {
                    IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS555S0200000_30(this, announcementViewModelLIZ, 17));
                    AnnouncementViewModel.al1(announcementViewModelLIZ);
                    Object obj = this.context;
                    if (obj instanceof LifecycleOwner) {
                        NextLiveData<AnnouncementInfo> nextLiveData = announcementViewModelLIZ.f6226m;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                        nextLiveData.observe((LifecycleOwner) obj, new AObjectS167S0100000_30(this, 26));
                    }
                }
            } else {
                announcementViewModelLIZ = null;
            }
            this.p = announcementViewModelLIZ;
        }
        this.k = new ALambdaS914S0100000_30(this, 361);
        this.l = new ALambdaS861S0100000_30(this, 283);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bh(com.bytedance.android.livesdk.announce.AnnouncementInfo r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r6.scheduledTimeText
            r1.append(r0)
            java.lang.String r0 = " | "
            r1.append(r0)
            java.lang.String r0 = r6.content
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0ajb r0 = X.C950560ajb.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 4
            java.lang.String r2 = "去填写"
            r1 = 2
            if (r0 == 0) goto L54
            int r0 = r6.auditStatus
            if (r0 != r1) goto L4f
            java.lang.String r4 = "上墙预告内容未通过审核，请重新填写"
        L32:
            X.0nVQ r0 = r5.h
            r1 = 0
            if (r0 == 0) goto L3c
            r0.q = r4
            r0.LJIJ(r1)
        L3c:
            X.0nVQ r0 = r5.h
            if (r0 == 0) goto L43
            r0.LJIIJ(r2, r1)
        L43:
            X.0nVQ r1 = r5.h
            if (r1 == 0) goto L4e
            r0 = 0
            r1.y = r0
            r0 = 1
            com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem.LJ(r1, r0)
        L4e:
            return
        L4f:
            if (r0 != r3) goto L60
            java.lang.String r4 = "上墙预告内容已过期，请重新填写"
            goto L32
        L54:
            int r0 = r6.auditStatus
            if (r0 != r1) goto L5b
            java.lang.String r4 = "上次提交内容未通过审核，请重新填写"
            goto L32
        L5b:
            if (r0 != r3) goto L60
            java.lang.String r4 = "上次提交内容已过期，请重新填写"
            goto L32
        L60:
            java.lang.String r2 = "修改"
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.PreviewAnnouncementWidget.Bh(com.bytedance.android.livesdk.announce.AnnouncementInfo):void");
    }

    public final void Ch(AnnouncementInfo announcementInfo) {
        String strRelease;
        if (announcementInfo != null && !Intrinsics.areEqual(announcementInfo.available, Boolean.FALSE) && announcementInfo.isValid()) {
            if (announcementInfo.bannedStatus == 1) {
                C1441490nVQ c1441490nVQ = this.h;
                if (c1441490nVQ != null) {
                    c1441490nVQ.LJIIJ("已封禁", false);
                }
                if (announcementInfo.banType == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("由于你未按时开播，功能将停用至");
                    sb.append(AnnouncementTimeHelper.LIZ.formatBanTime(announcementInfo.banFinishTime * 1000));
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("功能暂被停用，将于");
                    sb2.append(AnnouncementTimeHelper.LIZ.formatBanTime(announcementInfo.banFinishTime * 1000));
                    sb2.append("恢复");
                    strRelease = StringBuilderCache.release(sb2);
                }
                C1441490nVQ c1441490nVQ2 = this.h;
                if (c1441490nVQ2 != null) {
                    c1441490nVQ2.y = strRelease;
                    BasePreviewToolbarItem.LJ(c1441490nVQ2, false);
                    return;
                }
                return;
            }
            Bh(announcementInfo);
            return;
        }
        C1441490nVQ c1441490nVQ3 = this.h;
        if (c1441490nVQ3 != null) {
            c1441490nVQ3.LJIIIZ();
        }
        C1441490nVQ c1441490nVQ4 = this.h;
        if (c1441490nVQ4 != null) {
            c1441490nVQ4.q = null;
            c1441490nVQ4.LJIJ(true);
        }
        C1441490nVQ c1441490nVQ5 = this.h;
        if (c1441490nVQ5 == null) {
            return;
        }
        c1441490nVQ5.y = null;
        BasePreviewToolbarItem.LJ(c1441490nVQ5, true);
    }
}
