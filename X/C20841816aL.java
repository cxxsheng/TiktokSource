package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20841816aL implements InterfaceC205165159s {
    public final String LIZ;

    public C20841816aL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ILiveAnnouncementOuterService[");
        sb.append(hashCode());
        sb.append(']');
        this.LIZ = StringBuilderCache.release(sb);
    }

    public final void LIZIZ() {
        Lazy lazy = ServiceCache.LIZ;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAnnouncementService.class);
        if (iAnnouncementService == null) {
            C1EWD.LIZJ(6, this.LIZ, "null inner announcementService,skip open!!");
        } else {
            iAnnouncementService.fetchAnnouncement();
        }
    }

    public final Observable<Boolean> LIZJ() {
        Lazy lazy = ServiceCache.LIZ;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAnnouncementService.class);
        if (iAnnouncementService == null) {
            C1EWD.LIZJ(6, this.LIZ, "null inner announcementService,skip open!!");
            return null;
        }
        return iAnnouncementService.getAnnouncementObserver();
    }

    public final void LJ(Context context, String appointmentId) {
        Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
        Lazy lazy = ServiceCache.LIZ;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAnnouncementService.class);
        if (iAnnouncementService == null) {
            C1EWD.LIZJ(6, this.LIZ, "null inner announcementService,skip open!!");
        } else {
            iAnnouncementService.removeAudienceAnnounceCalendar(context, appointmentId);
        }
    }

    public final boolean LIZ(Context context, long j, String anchorId, String nickName, Map logParams) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        Lazy lazy = ServiceCache.LIZ;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAnnouncementService.class);
        if (iAnnouncementService == null) {
            C1EWD.LIZJ(6, this.LIZ, "null inner announcementService,skip open!!");
            return false;
        }
        return iAnnouncementService.addAudienceAnnounceCalendar(context, j, anchorId, nickName, 100, logParams, null);
    }

    public final void LIZLLL(FragmentActivity context, Long l, final InterfaceC20844216aj interfaceC20844216aj, Long l2, int i, Long l3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = ServiceCache.LIZ;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAnnouncementService.class);
        if (iAnnouncementService == null) {
            C1EWD.LIZJ(6, this.LIZ, "null inner announcementService,skip open!!");
        } else {
            iAnnouncementService.openAnnouncementChooseDialogOpt(new OpenAnnounceChooseConfig(context, i, new AnonymousClass1890() { // from class: X.16ai
                @Override // X.AnonymousClass1890
                public final void LIZ() {
                    InterfaceC20844216aj interfaceC20844216aj2 = interfaceC20844216aj;
                    if (interfaceC20844216aj2 != null) {
                        interfaceC20844216aj2.LIZ();
                    }
                }

                @Override // X.AnonymousClass1890
                public final void LIZIZ() {
                    InterfaceC20844216aj interfaceC20844216aj2 = interfaceC20844216aj;
                    if (interfaceC20844216aj2 != null) {
                        interfaceC20844216aj2.LIZIZ();
                    }
                }

                @Override // X.AnonymousClass1890
                public final void LIZJ(IAnnouncementService.CloseAction closeAction) {
                    Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                }

                @Override // X.AnonymousClass1890
                public final void LJ(IAnnouncementService.CloseAction closeAction) {
                    Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                }

                @Override // X.AnonymousClass1890
                public final void LJFF(IAnnouncementService.CloseAction closeAction) {
                    Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                }

                @Override // X.AnonymousClass1890
                public final void LJI(IAnnouncementService.CloseAction closeAction) {
                    Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                }

                @Override // X.AnonymousClass1890
                public final void LIZLLL(Map<String, String> returnsInfo) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(returnsInfo, "returnsInfo");
                    Object obj = null;
                    try {
                        IAnnouncementService.Companion.getClass();
                        String str = returnsInfo.get("announcement_id");
                        if (str != null) {
                            objCreateFailure = Long.valueOf(Long.parseLong(str));
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ann3.LiveAnnouncementOuterService$openAnnouncementChooseDialog$2", "onBackData", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    Long l4 = (Long) obj;
                    InterfaceC20844216aj interfaceC20844216aj2 = interfaceC20844216aj;
                    if (interfaceC20844216aj2 != null) {
                        interfaceC20844216aj2.LIZJ(l4);
                    }
                    InterfaceC20844216aj interfaceC20844216aj3 = interfaceC20844216aj;
                    if (interfaceC20844216aj3 != null) {
                        interfaceC20844216aj3.LIZLLL(returnsInfo);
                    }
                }
            }, null, l, l2, l3, map, 8));
        }
    }
}
