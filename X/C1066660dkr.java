package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066660dkr extends AbstractC1079860e69 {
    public static final float c = UIUtils.dip2Px(ApplicationHolder.getApplication().getApplicationContext(), 12.0f);
    public static final int d = UIUtils.getScreenWidth(ApplicationHolder.getApplication().getApplicationContext());
    public static final float e = UIUtils.dip2Px(ApplicationHolder.getApplication().getApplicationContext(), 34.0f);
    public Aweme a;
    public View b;

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                this.a = videoItemParams.getAweme();
                this.b = getQuery().find(R.id.ph9).view();
                AbstractC1033930cu4 abstractC1033930cu4 = new AbstractC1033930cu4() { // from class: X.0dkq
                    @Override // X.AbstractC1033930cu4
                    public final void LIZLLL(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        if (NoDoubleClickUtils.isDoubleClick(view)) {
                            return;
                        }
                        final C1066660dkr c1066660dkr = this.a;
                        if (c1066660dkr.a != null) {
                            final String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            IExternalService orNull = IExternalService.Companion.getOrNull();
                            if (orNull != null) {
                                orNull.asyncService("FansToolsPostActionPresenter", new IExternalService.ServiceLoadCallback() { // from class: X.0dkp
                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onDismiss() {
                                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onFailed() {
                                        IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onOK() {
                                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onLoad(AsyncAVService service, long j) {
                                        String groupIdForMob;
                                        Intrinsics.checkNotNullParameter(service, "service");
                                        IRecordService iRecordServiceRecordService = service.uiService().recordService();
                                        Context context = c1066660dkr.getQContext().context();
                                        RecordConfig.Builder builder = new RecordConfig.Builder();
                                        builder.shootWay("fanstong");
                                        builder.enterMethod("video_detail");
                                        builder.enterFrom(c1066660dkr.videoItemParams.getEventType());
                                        Aweme aweme = c1066660dkr.a;
                                        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
                                            groupIdForMob = "";
                                        }
                                        builder.groupId(groupIdForMob);
                                        builder.creationId(string);
                                        iRecordServiceRecordService.startRecord(context, builder.build());
                                    }
                                });
                            }
                        }
                    }
                };
                View view = this.b;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view = null;
                }
                UIUtils.updateLayout(view, (d * 260) / 375, (int) e);
                View view3 = this.b;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view3 = null;
                }
                UIUtils.updateLayoutMargin(view3, -3, (int) c, -3, -3);
                View view4 = this.b;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view4 = null;
                }
                view4.setVisibility(0);
                View view5 = this.b;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    view2 = view5;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, abstractC1033930cu4);
            }
        }
    }
}
