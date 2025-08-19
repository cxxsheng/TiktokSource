package X;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.android.live.base.model.message.IRoomIntroMessage;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0odT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484920odT extends AbstractC1588890rLA {
    public static Disposable p;
    public static boolean q;
    public static final int r = C1621630sBy.LIZJ(10.0f);
    public static final int s = C1621630sBy.LIZJ(2.0f);

    /* renamed from: t, reason: collision with root package name */
    public static final int f3395t = (int) C1621630sBy.LIZIZ(20.0f);
    public static final Boolean u = new SettingKey<Boolean>() { // from class: X.081Y
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static String v = "";
    public static final int w = 19;
    public final boolean b;
    public final InterfaceC1588880rL9 c;
    public final DataCenter d;
    public final ConstraintLayout e;
    public final SimpleDraweeView f;
    public final ViewGroup g;
    public final TextView h;
    public final TextView i;
    public final ViewGroup j;
    public final HSImageView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public long f3396m;
    public IRoomIntroMessage n;
    public boolean o;

    @Override // X.AbstractC1588890rLA
    public final void detachFromWindow() {
        C1484900odR.LIZLLL(SystemClock.elapsedRealtime() - this.f3396m);
        Disposable disposable = p;
        if (disposable != null) {
            disposable.dispose();
        }
        q = false;
    }

    @Override // X.AbstractC1588890rLA
    public final void attachToWindow() {
        String enterFromMerge;
        List<IRoomIntroLabel> labelV2;
        String str;
        C0B36 liveOntologyRecord;
        this.f3396m = SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "click");
        String str2 = v;
        if (str2 != null) {
            linkedHashMap.put("label_tag", str2);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_detail_audience_show", linkedHashMap, IRoom.class, C274780Aj3.class);
        if (!this.o) {
            this.o = true;
            C265080AKh c265080AKh = null;
            List<IRoomIntroLabel> labelV22 = null;
            String str3 = "";
            if (this.b) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                IRoomIntroMessage iRoomIntroMessage = this.n;
                if (iRoomIntroMessage != null) {
                    labelV22 = iRoomIntroMessage.getLabelV2();
                }
                String strLIZIZ = C1484930odU.LIZIZ(labelV22);
                if (strLIZIZ != null) {
                    str3 = strLIZIZ;
                }
                linkedHashMap2.put("label_text", str3);
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_room_detail_anchor_show", linkedHashMap2, IRoom.class);
                return;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
            if (iMiddlewareLiveService == null || (liveOntologyRecord = iMiddlewareLiveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
                enterFromMerge = "";
            }
            linkedHashMap3.put("drawer_page", enterFromMerge);
            IRoomIntroMessage iRoomIntroMessage2 = this.n;
            if (iRoomIntroMessage2 != null) {
                labelV2 = iRoomIntroMessage2.getLabelV2();
            } else {
                labelV2 = null;
            }
            String strLIZIZ2 = C1484930odU.LIZIZ(labelV2);
            if (strLIZIZ2 != null) {
                str3 = strLIZIZ2;
            }
            linkedHashMap3.put("label_text", str3);
            IRoomIntroMessage iRoomIntroMessage3 = this.n;
            if (iRoomIntroMessage3 instanceof C265080AKh) {
                c265080AKh = (C265080AKh) iRoomIntroMessage3;
            }
            if (C1484900odR.LIZIZ(c265080AKh)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap3.put("has_poi", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_room_detail_audience_show", linkedHashMap3, C274780Aj3.class, IRoom.class);
        }
    }

    @Override // X.AbstractC1588890rLA
    public final void h2(AbstractC1587520rIx<?> abstractC1587520rIx, int i, C1588990rLK c1588990rLK) {
        T t2;
        if ((abstractC1587520rIx instanceof C1587710rJG) && (t2 = abstractC1587520rIx.LIZIZ) != 0) {
            IRoomIntroMessage iRoomIntroMessage = (IRoomIntroMessage) t2;
            this.n = iRoomIntroMessage;
            Intrinsics.checkNotNull(iRoomIntroMessage);
            C1484900odR.LIZ(iRoomIntroMessage, this.e, this.f, this.g, this.h, this.i, c1588990rLK, this.b, this.c, this.j, this.k, this.l, this.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1484920odT(View itemView, boolean z, C1589640rMN textMessageConfig, DataCenter dataCenter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(textMessageConfig, "textMessageConfig");
        this.b = z;
        this.c = textMessageConfig;
        this.d = dataCenter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = constraintLayout;
        this.f = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._08__res_0x7f0ab104);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.zz6);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.text_view);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id._0an_res_0x7f0aab7d);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.txa);
        this.k = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.t2x);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.tsc);
    }
}
