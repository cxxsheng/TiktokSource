package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.mannor.method.UrlModel;
import com.ss.android.mannor_data.model.AdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21502918ym implements InterfaceC2230271CAs {
    public final C21505918zG LIZ;

    public C21502918ym(C21505918zG c21505918zG) {
        this.LIZ = c21505918zG;
    }

    @Override // X.InterfaceC2230271CAs
    public final void LJ(String tag, JSONObject extraParams, JSONObject adExtraParams) {
        InterfaceC21502718yk interfaceC21502718yk;
        String string;
        String string2;
        Long groupId;
        Long creativeId;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(adExtraParams, "adExtraParams");
        if (this.LIZ == null) {
            return;
        }
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (interfaceC21502718yk = c190bLIZ.LIZIZ) != null) {
            AdData adData = this.LIZ.LIZIZ;
            if (adData != null && (creativeId = adData.getCreativeId()) != null) {
                string = creativeId.toString();
            } else {
                string = null;
            }
            C21505918zG c21505918zG = this.LIZ;
            String str = c21505918zG.LIZJ;
            AdData adData2 = c21505918zG.LIZIZ;
            if (adData2 != null && (groupId = adData2.getGroupId()) != null) {
                string2 = groupId.toString();
            } else {
                string2 = null;
            }
            interfaceC21502718yk.LIZ("play_failed", tag, "umeng", null, string, str, string2, adExtraParams, extraParams);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发送play_failed埋点: ");
        sb.append(tag);
        sb.append(", extra: ");
        sb.append(extraParams);
        sb.append(", adExtra: ");
        sb.append(adExtraParams);
        C557801zh.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2230271CAs
    public final void LIZ(String tag, JSONObject extraParams, JSONObject adExtraParams) {
        String playTrackUrlList;
        Object objCreateFailure;
        InterfaceC21502718yk interfaceC21502718yk;
        Long creativeId;
        InterfaceC21502718yk interfaceC21502718yk2;
        String string;
        String string2;
        Long groupId;
        Long creativeId2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(adExtraParams, "adExtraParams");
        if (this.LIZ == null) {
            return;
        }
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        String playTrackUrlList2 = null;
        if (c190bLIZ != null && (interfaceC21502718yk2 = c190bLIZ.LIZIZ) != null) {
            AdData adData = this.LIZ.LIZIZ;
            if (adData != null && (creativeId2 = adData.getCreativeId()) != null) {
                string = creativeId2.toString();
            } else {
                string = null;
            }
            C21505918zG c21505918zG = this.LIZ;
            String str = c21505918zG.LIZJ;
            AdData adData2 = c21505918zG.LIZIZ;
            if (adData2 != null && (groupId = adData2.getGroupId()) != null) {
                string2 = groupId.toString();
            } else {
                string2 = null;
            }
            interfaceC21502718yk2.LIZ("play", tag, "umeng", null, string, str, string2, adExtraParams, extraParams);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发送play埋点: ");
        sb.append(tag);
        sb.append(", extra: ");
        sb.append(extraParams);
        sb.append(", adExtra: ");
        sb.append(adExtraParams);
        C557801zh.LIZ(StringBuilderCache.release(sb));
        AdData adData3 = this.LIZ.LIZIZ;
        if (adData3 != null && (playTrackUrlList = adData3.getPlayTrackUrlList()) != null && playTrackUrlList.length() > 0) {
            try {
                UrlModel urlModel = (UrlModel) new Gson().fromJson(playTrackUrlList, UrlModel.class);
                if (urlModel == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = urlModel.getUrlList();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mannor_core.man.adevent.MannorAdEventReportService", "rvipl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            List list = (List) objCreateFailure;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String str2 = (String) obj;
                    if (str2 != null && str2.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                C190B c190bLIZ2 = C21505118z8.LIZ.LIZ();
                if (c190bLIZ2 != null && (interfaceC21502718yk = c190bLIZ2.LIZIZ) != null) {
                    AdData adData4 = this.LIZ.LIZIZ;
                    if (adData4 == null) {
                        creativeId = null;
                    } else {
                        creativeId = adData4.getCreativeId();
                    }
                    C21505918zG c21505918zG2 = this.LIZ;
                    String str3 = c21505918zG2.LIZJ;
                    AdData adData5 = c21505918zG2.LIZIZ;
                    if (adData5 != null) {
                        adData5.getGroupId();
                    }
                    AdData adData6 = this.LIZ.LIZIZ;
                    if (adData6 != null) {
                        adData6.getAdId();
                    }
                    interfaceC21502718yk.track("play", arrayList, creativeId, str3);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        AdData adData7 = this.LIZ.LIZIZ;
        if (adData7 != null) {
            playTrackUrlList2 = adData7.getPlayTrackUrlList();
        }
        C557801zh.LIZ(Intrinsics.stringPlus("发送play三方监测失败, play track url: ", playTrackUrlList2));
    }

    @Override // X.InterfaceC2230271CAs
    public final void LIZIZ(String tag, JSONObject extraParams, JSONObject adExtraParams) {
        C21503318yq c21503318yq;
        String trackUrlList;
        Object objCreateFailure;
        InterfaceC21502718yk interfaceC21502718yk;
        Long creativeId;
        InterfaceC21502718yk interfaceC21502718yk2;
        String string;
        String string2;
        Long groupId;
        Long creativeId2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(adExtraParams, "adExtraParams");
        C21505918zG c21505918zG = this.LIZ;
        String trackUrlList2 = null;
        if (c21505918zG == null) {
            c21503318yq = null;
        } else {
            c21503318yq = c21505918zG.LJIILL;
        }
        if (!Intrinsics.areEqual(c21503318yq, C21503318yq.LJI)) {
            return;
        }
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (interfaceC21502718yk2 = c190bLIZ.LIZIZ) != null) {
            AdData adData = this.LIZ.LIZIZ;
            if (adData != null && (creativeId2 = adData.getCreativeId()) != null) {
                string = creativeId2.toString();
            } else {
                string = null;
            }
            C21505918zG c21505918zG2 = this.LIZ;
            String str = c21505918zG2.LIZJ;
            AdData adData2 = c21505918zG2.LIZIZ;
            if (adData2 != null && (groupId = adData2.getGroupId()) != null) {
                string2 = groupId.toString();
            } else {
                string2 = null;
            }
            interfaceC21502718yk2.LIZ("show", tag, "umeng", null, string, str, string2, adExtraParams, extraParams);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("手动发送show埋点: ");
        sb.append(tag);
        sb.append(", extra: ");
        sb.append(extraParams);
        sb.append(", adExtra: ");
        sb.append(adExtraParams);
        C557801zh.LIZ(StringBuilderCache.release(sb));
        AdData adData3 = this.LIZ.LIZIZ;
        if (adData3 != null && (trackUrlList = adData3.getTrackUrlList()) != null && trackUrlList.length() > 0) {
            try {
                UrlModel urlModel = (UrlModel) new Gson().fromJson(trackUrlList, UrlModel.class);
                if (urlModel == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = urlModel.getUrlList();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mannor_core.man.adevent.MannorAdEventReportService", "reportAdShow", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            List list = (List) objCreateFailure;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String str2 = (String) obj;
                    if (str2 != null && str2.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                C190B c190bLIZ2 = C21505118z8.LIZ.LIZ();
                if (c190bLIZ2 != null && (interfaceC21502718yk = c190bLIZ2.LIZIZ) != null) {
                    AdData adData4 = this.LIZ.LIZIZ;
                    if (adData4 == null) {
                        creativeId = null;
                    } else {
                        creativeId = adData4.getCreativeId();
                    }
                    C21505918zG c21505918zG3 = this.LIZ;
                    String str3 = c21505918zG3.LIZJ;
                    AdData adData5 = c21505918zG3.LIZIZ;
                    if (adData5 != null) {
                        adData5.getGroupId();
                    }
                    AdData adData6 = this.LIZ.LIZIZ;
                    if (adData6 != null) {
                        adData6.getAdId();
                    }
                    interfaceC21502718yk.track("show", arrayList, creativeId, str3);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        AdData adData7 = this.LIZ.LIZIZ;
        if (adData7 != null) {
            trackUrlList2 = adData7.getTrackUrlList();
        }
        C557801zh.LIZ(Intrinsics.stringPlus("手动发送show三方监测失败, track url: ", trackUrlList2));
    }

    public final void LJFF(String tag, JSONObject extraParams, JSONObject adExtraParams) {
        String clickTrackUrlList;
        Object objCreateFailure;
        InterfaceC21502718yk interfaceC21502718yk;
        Long creativeId;
        InterfaceC21502718yk interfaceC21502718yk2;
        String string;
        String string2;
        Long groupId;
        Long creativeId2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(adExtraParams, "adExtraParams");
        if (this.LIZ == null) {
            return;
        }
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        String clickTrackUrlList2 = null;
        if (c190bLIZ != null && (interfaceC21502718yk2 = c190bLIZ.LIZIZ) != null) {
            AdData adData = this.LIZ.LIZIZ;
            if (adData != null && (creativeId2 = adData.getCreativeId()) != null) {
                string = creativeId2.toString();
            } else {
                string = null;
            }
            C21505918zG c21505918zG = this.LIZ;
            String str = c21505918zG.LIZJ;
            AdData adData2 = c21505918zG.LIZIZ;
            if (adData2 != null && (groupId = adData2.getGroupId()) != null) {
                string2 = groupId.toString();
            } else {
                string2 = null;
            }
            interfaceC21502718yk2.LIZ("realtime_click", tag, "umeng", "button", string, str, string2, adExtraParams, extraParams);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发送click埋点: ");
        sb.append(tag);
        sb.append(", refer: ");
        sb.append("button");
        sb.append(", extra: ");
        sb.append(extraParams);
        sb.append(", adExtra: ");
        sb.append(adExtraParams);
        C557801zh.LIZ(StringBuilderCache.release(sb));
        AdData adData3 = this.LIZ.LIZIZ;
        if (adData3 != null && (clickTrackUrlList = adData3.getClickTrackUrlList()) != null && clickTrackUrlList.length() > 0) {
            try {
                UrlModel urlModel = (UrlModel) new Gson().fromJson(clickTrackUrlList, UrlModel.class);
                if (urlModel == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = urlModel.getUrlList();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mannor_core.man.adevent.MannorAdEventReportService", "reportAdClick", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            List list = (List) objCreateFailure;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String str2 = (String) obj;
                    if (str2 != null && str2.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                C190B c190bLIZ2 = C21505118z8.LIZ.LIZ();
                if (c190bLIZ2 != null && (interfaceC21502718yk = c190bLIZ2.LIZIZ) != null) {
                    AdData adData4 = this.LIZ.LIZIZ;
                    if (adData4 == null) {
                        creativeId = null;
                    } else {
                        creativeId = adData4.getCreativeId();
                    }
                    C21505918zG c21505918zG2 = this.LIZ;
                    String str3 = c21505918zG2.LIZJ;
                    AdData adData5 = c21505918zG2.LIZIZ;
                    if (adData5 != null) {
                        adData5.getGroupId();
                    }
                    AdData adData6 = this.LIZ.LIZIZ;
                    if (adData6 != null) {
                        adData6.getAdId();
                    }
                    interfaceC21502718yk.track("click", arrayList, creativeId, str3);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        AdData adData7 = this.LIZ.LIZIZ;
        if (adData7 != null) {
            clickTrackUrlList2 = adData7.getClickTrackUrlList();
        }
        C557801zh.LIZ(Intrinsics.stringPlus("发送click三方监测失败，click track url: ", clickTrackUrlList2));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0113  */
    @Override // X.InterfaceC2230271CAs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r13, long r14, org.json.JSONObject r16, org.json.JSONObject r17) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21502918ym.LIZJ(java.lang.String, long, org.json.JSONObject, org.json.JSONObject):void");
    }

    @Override // X.InterfaceC2230271CAs
    public final void LIZLLL(String tag, long j, JSONObject extraParams, JSONObject adExtraParams) {
        long jFloatValue;
        String effectivePlayTrackUrlList;
        Object objCreateFailure;
        InterfaceC21502718yk interfaceC21502718yk;
        Long creativeId;
        Float effectivePlayTime;
        InterfaceC21502718yk interfaceC21502718yk2;
        String string;
        String string2;
        Long groupId;
        Long creativeId2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(adExtraParams, "adExtraParams");
        if (this.LIZ == null) {
            return;
        }
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        String effectivePlayTrackUrlList2 = null;
        if (c190bLIZ != null && (interfaceC21502718yk2 = c190bLIZ.LIZIZ) != null) {
            AdData adData = this.LIZ.LIZIZ;
            if (adData != null && (creativeId2 = adData.getCreativeId()) != null) {
                string = creativeId2.toString();
            } else {
                string = null;
            }
            C21505918zG c21505918zG = this.LIZ;
            String str = c21505918zG.LIZJ;
            AdData adData2 = c21505918zG.LIZIZ;
            if (adData2 != null && (groupId = adData2.getGroupId()) != null) {
                string2 = groupId.toString();
            } else {
                string2 = null;
            }
            interfaceC21502718yk2.LIZ("play_break", tag, "umeng", null, string, str, string2, adExtraParams, extraParams);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发送play_break埋点: ");
        sb.append(tag);
        sb.append(", extra: ");
        sb.append(extraParams);
        sb.append(", adExtra: ");
        sb.append(adExtraParams);
        C557801zh.LIZ(StringBuilderCache.release(sb));
        AdData adData3 = this.LIZ.LIZIZ;
        if (adData3 != null && (effectivePlayTime = adData3.getEffectivePlayTime()) != null) {
            jFloatValue = (long) effectivePlayTime.floatValue();
        } else {
            jFloatValue = 3;
        }
        if (j < jFloatValue * 1000) {
            return;
        }
        AdData adData4 = this.LIZ.LIZIZ;
        if (adData4 != null && (effectivePlayTrackUrlList = adData4.getEffectivePlayTrackUrlList()) != null && effectivePlayTrackUrlList.length() > 0) {
            try {
                UrlModel urlModel = (UrlModel) new Gson().fromJson(effectivePlayTrackUrlList, UrlModel.class);
                if (urlModel == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = urlModel.getUrlList();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mannor_core.man.adevent.MannorAdEventReportService", "reportVideoPlayBreak", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            List list = (List) objCreateFailure;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String str2 = (String) obj;
                    if (str2 != null && str2.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                C190B c190bLIZ2 = C21505118z8.LIZ.LIZ();
                if (c190bLIZ2 != null && (interfaceC21502718yk = c190bLIZ2.LIZIZ) != null) {
                    AdData adData5 = this.LIZ.LIZIZ;
                    if (adData5 == null) {
                        creativeId = null;
                    } else {
                        creativeId = adData5.getCreativeId();
                    }
                    C21505918zG c21505918zG2 = this.LIZ;
                    String str3 = c21505918zG2.LIZJ;
                    AdData adData6 = c21505918zG2.LIZIZ;
                    if (adData6 != null) {
                        adData6.getGroupId();
                    }
                    AdData adData7 = this.LIZ.LIZIZ;
                    if (adData7 != null) {
                        adData7.getAdId();
                    }
                    interfaceC21502718yk.track("play_valid", arrayList, creativeId, str3);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        AdData adData8 = this.LIZ.LIZIZ;
        if (adData8 != null) {
            effectivePlayTrackUrlList2 = adData8.getEffectivePlayTrackUrlList();
        }
        C557801zh.LIZ(Intrinsics.stringPlus("发送play_valid三方监测失败, play valid track url: ", effectivePlayTrackUrlList2));
    }
}
