package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveTitleStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCoreLogOptimizeSettings;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ch9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241281Ch9 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJ(final String str) {
        if (QPerformanceOptAB.LIZ()) {
            Task.callInBackground(new Callable() { // from class: X.08Gw
                public final /* synthetic */ String a = "notice_list";

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    CrashlyticsWrapper.log(4, this.a, str);
                    return Unit.INSTANCE;
                }
            });
        } else {
            CrashlyticsWrapper.log(4, "notice_list", str);
        }
    }

    public static void LIZJ(C2241291ChA data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("status", data.LIZ);
        eventMapBuilder.appendParam("notice_type", data.LIZIZ);
        eventMapBuilder.appendParam("is_high_fans", data.LIZJ);
        eventMapBuilder.appendParam("interaction_group_type", data.LJ);
        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, 0);
        Integer num = data.LIZLLL;
        if (num != null) {
            eventMapBuilder.appendParam("is_empty_list", num.intValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_request", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMonitor", "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMonitor$ListLogger", "logNotice", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/NoticeLogData;)V", "0");
    }

    @JvmStatic
    public static final void LJII(NoticeResponse noticeResponse) {
        String str;
        Integer numValueOf;
        Boolean boolValueOf;
        Integer numValueOf2;
        Long lValueOf;
        Long lValueOf2;
        List<BaseNotice> list;
        String strLIZ;
        String baseStr;
        String aid;
        String strLIZ2;
        List<BaseNotice> list2;
        if (noticeResponse == null) {
            str = "== null";
        } else {
            BaseResponse.ServerTimeExtra serverTimeExtra = noticeResponse.extra;
            if (serverTimeExtra == null || (str = serverTimeExtra.logid) == null) {
                str = "unknown";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get notice/list response\r\nresponse ");
        sb.append(str);
        sb.append(", items.size=");
        if (noticeResponse != null && (list2 = noticeResponse.items) != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", hasMore=");
        if (noticeResponse != null) {
            boolValueOf = Boolean.valueOf(noticeResponse.hasMore);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", total=");
        if (noticeResponse != null) {
            numValueOf2 = Integer.valueOf(noticeResponse.total);
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", maxTime=");
        if (noticeResponse != null) {
            lValueOf = Long.valueOf(noticeResponse.maxTime);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", minTime=");
        if (noticeResponse != null) {
            lValueOf2 = Long.valueOf(noticeResponse.minTime);
        } else {
            lValueOf2 = null;
        }
        sb.append(lValueOf2);
        LJ(StringBuilderCache.release(sb));
        Lazy lazy = NoticeCoreLogOptimizeSettings.LIZ;
        if (true == ((Boolean) NoticeCoreLogOptimizeSettings.LIZ.getValue()).booleanValue()) {
            StringBuilder sb2 = new StringBuilder("notice list:");
            if (noticeResponse != null && (list = noticeResponse.items) != null) {
                for (BaseNotice baseNotice : list) {
                    sb2.append("\n");
                    String strRelease = "empty";
                    if (baseNotice != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("n: ");
                        sb3.append(baseNotice.getNid());
                        sb3.append(", t: ");
                        sb3.append(baseNotice.getType());
                        sb3.append(", c: ");
                        sb3.append(baseNotice.getCreateTime());
                        sb3.append(", u: ");
                        sb3.append(baseNotice.getUserId());
                        sb3.append(", r: ");
                        sb3.append(baseNotice.hasRead);
                        sb3.append(", biz_id: ");
                        sb3.append(baseNotice.interactiveBizId);
                        sb3.append(", i: {");
                        C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
                        if (c2242301Cin != null) {
                            StringBuilder sb4 = new StringBuilder("c: ");
                            sb4.append(c2242301Cin.LJIIJ());
                            sb4.append(", t: ");
                            InteractiveTitleStruct interactiveTitleStructLJJIJIIJI = c2242301Cin.LJJIJIIJI();
                            if (interactiveTitleStructLJJIJIIJI != null) {
                                baseStr = interactiveTitleStructLJJIJIIJI.getBaseStr();
                            } else {
                                baseStr = null;
                            }
                            sb4.append(baseStr);
                            sb4.append(", st: ");
                            sb4.append(c2242301Cin.LJJIIZ());
                            sb4.append(", l_text: ");
                            sb4.append(c2242301Cin.getLabelText());
                            sb4.append(", l_type: ");
                            sb4.append(c2242301Cin.getLabelType());
                            sb4.append(", a_type: ");
                            sb4.append(c2242301Cin.LJFF());
                            sb4.append(", a_schema: ");
                            sb4.append(c2242301Cin.LJ());
                            sb4.append(", c_schema: ");
                            sb4.append(c2242301Cin.LJIIIIZZ());
                            sb4.append(", co_schema: ");
                            sb4.append(c2242301Cin.LJIILJJIL());
                            sb4.append(", aid: ");
                            Aweme aweme = c2242301Cin.getAweme();
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            sb4.append(aid);
                            sb4.append(", lite_i: ");
                            sb4.append(c2242301Cin.LJJI());
                            sb4.append(", lite_info: ");
                            C2241311ChC c2241311ChCLJJ = c2242301Cin.LJJ();
                            if (c2241311ChCLJJ != null) {
                                strLIZ2 = c2241311ChCLJJ.LIZ();
                            } else {
                                strLIZ2 = null;
                            }
                            sb4.append(strLIZ2);
                            strRelease = sb4.toString();
                        }
                        sb3.append(strRelease);
                        sb3.append("}, d: {");
                        C2240441Cfn c2240441Cfn = baseNotice.disableInfo;
                        if (c2240441Cfn != null) {
                            strLIZ = c2240441Cfn.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        sb3.append(strLIZ);
                        sb3.append("} ");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    sb2.append(strRelease);
                }
            }
            LJ(sb2.toString());
        }
    }

    @JvmStatic
    public static final void LJFF(int i, BaseNotice baseNotice) {
        String nid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Delete notice item(nid=");
        Integer numValueOf = null;
        if (baseNotice != null) {
            nid = baseNotice.getNid();
        } else {
            nid = null;
        }
        sb.append(nid);
        sb.append(", type=");
        if (baseNotice != null) {
            numValueOf = Integer.valueOf(baseNotice.getType());
        }
        sb.append(numValueOf);
        sb.append(", position=");
        sb.append(i);
        sb.append(')');
        LJ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZ(C2240991Cgg<? extends C14G8> payloads, int i, boolean z, Boolean bool) {
        String str;
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (i != 1) {
            return;
        }
        if (z) {
            if (!Intrinsics.areEqual(payloads.LIZIZ, "type_cache")) {
                str = "server_data";
            } else if (!(!Intrinsics.areEqual(payloads.LIZIZ, "type_cache"))) {
                str = "cache_data";
            } else {
                str = "unknown_data";
            }
        } else {
            str = "error_data";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("tab_name", C20280414Gx.LIZ(payloads.LJ));
        eventMapBuilder.appendParam("source", str);
        if (!z && bool != null) {
            eventMapBuilder.appendParam("has_cache", SocialExtentionsKt.LIZIZ(bool));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_list_show_status", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMonitor", "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMonitor$ListLogger", "logListShowStatus", "(Lcom/ss/android/ugc/aweme/socialnotice/quick/repository/datasource/DataSourcePayLoads;IZLjava/lang/Boolean;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJI(long j, long j2, int i, Integer num, int i2, int i3, int i4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Try to fetch notice/list with [maxTime=");
        sb.append(j);
        sb.append(", minTime=");
        sb.append(j2);
        sb.append(", count=");
        sb.append(20);
        sb.append(", noticeType=");
        sb.append(i);
        sb.append(", topGroup=");
        sb.append(num);
        sb.append(", markRead=");
        sb.append(i2);
        sb.append(", addressBookAccess=");
        sb.append(i3);
        sb.append(", gpsAccess=");
        sb.append(i4);
        sb.append(']');
        LJ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZIZ(int i, Integer num, String str, int i2, int i3, Integer num2, Integer num3, int i4, int i5) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("status", i);
        eventMapBuilder.appendParam("notice_type", i2);
        eventMapBuilder.appendParam("is_high_fans", i3);
        eventMapBuilder.appendParam("interaction_group_type", i4);
        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, i5);
        if (num != null) {
            eventMapBuilder.appendParam("error_code", num.intValue());
        }
        if (str != null) {
            eventMapBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str);
        }
        if (num2 != null) {
            eventMapBuilder.appendParam("is_empty_list", num2.intValue());
        }
        if (num3 != null) {
            eventMapBuilder.appendParam("is_server_error", num3.intValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_request", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMonitor", "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMonitor$ListLogger", "logNotice", "(ILjava/lang/Integer;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;II)V", ProfileManager.VERSION);
    }
}
