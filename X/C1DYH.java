package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.social.utils.PrivateTabManager;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DYH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DYH {
    public final ConcurrentHashSet<String> LIZ = new ConcurrentHashSet<>();
    public final ConcurrentHashSet<String> LIZIZ = new ConcurrentHashSet<>();
    public boolean LIZJ;
    public boolean LIZLLL;

    public static String LIZ(C1DY5 c1dy5) {
        if (c1dy5 instanceof C1DXE) {
            return "encourage";
        }
        if (c1dy5 instanceof C2261391DWk) {
            return "item_interaction";
        }
        if (c1dy5 instanceof C1698870uCY) {
            return "top100";
        }
        if (c1dy5 instanceof C1698880uCZ) {
            return "top_creator";
        }
        if (c1dy5 instanceof C2261361DWh) {
            return "pin_top";
        }
        if (c1dy5 instanceof C1693100u3F) {
            return "pay_item";
        }
        if (c1dy5 instanceof C2261381DWj) {
            return "collection_soon";
        }
        if (c1dy5 instanceof C2261341DWf) {
            return "fresh";
        }
        if (c1dy5 instanceof C2261601DXf) {
            return "trending";
        }
        if (c1dy5 instanceof C1DXU) {
            return "biz_account";
        }
        if (c1dy5 instanceof C1693140u3J) {
            return "create_together";
        }
        if (c1dy5 instanceof AbstractC2261701DXp) {
            return "post_reach";
        }
        if (c1dy5 instanceof C2261351DWg) {
            return "episode_rank";
        }
        if (c1dy5 instanceof C2261401DWl) {
            return "unread";
        }
        if (c1dy5 instanceof C1698860uCX) {
            return "mute";
        }
        return "";
    }

    public final void LIZLLL(CombineMixListResponse response) {
        String str;
        Intrinsics.checkNotNullParameter(response, "response");
        if (PrivateTabManager.LIZJ() && !this.LIZJ) {
            int totalCount = response.getTotalCount();
            Integer entranceStyle = response.getEntranceStyle();
            if (entranceStyle != null && entranceStyle.intValue() == 2) {
                if (response.getCoverListToShow().isEmpty()) {
                    str = "default";
                } else {
                    str = UGCMonitor.TYPE_PHOTO;
                }
            } else {
                str = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("item_cnt", totalCount);
            if (str != null) {
                eventMapBuilderNewBuilder.appendParam("status", str);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("private_album_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.RecorderMobRecorder", "com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.RecorderMobRecorder", "mobPrivateAlbumEntranceShow", "(Lcom/ss/android/ugc/aweme/profile/panda/network/response/CombineMixListResponse;)V", "0");
            this.LIZJ = true;
        }
    }

    public final void LJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            PandaLog.LIZLLL("RecorderMobRecorder", "mobUnLoginGuideShow uid is null, return");
            return;
        }
        if (this.LIZLLL) {
            PandaLog.LIZLLL("RecorderMobRecorder", "mobUnLoginGuideShow has show, return");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        eventMapBuilderNewBuilder.appendParam("tab_name", "output");
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        eventMapBuilderNewBuilder.appendParam("did", DeviceRegisterManager.getDeviceId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_shield_album_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.RecorderMobRecorder", "com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.RecorderMobRecorder", "mobUnLoginGuideShow", "(Ljava/lang/String;)V", "0");
        this.LIZLLL = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r13, com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder r14) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DYH.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder):void");
    }

    public final void LIZJ(String enterfrom, Aweme aweme, int i, C1DY5 currentLabel) {
        String strRelease;
        String source;
        String title;
        String bizLogExtra;
        int iIntValue;
        String str;
        String bizData;
        JSONObject jSONObjectOrNull;
        UrlModel cover;
        Integer width;
        UrlModel cover2;
        Integer height;
        CoverTopLeftCorner coverTopLeftCornerLIZIZ;
        CoverTopLeftCorner coverTopLeftCornerLIZIZ2;
        CoverTopLeftCorner coverTopLeftCornerLIZIZ3;
        Intrinsics.checkNotNullParameter(enterfrom, "enterfrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(currentLabel, "currentLabel");
        String aid = aweme.getAid();
        String str2 = "";
        if (aid == null) {
            aid = "";
        }
        String strLIZ = LIZ(currentLabel);
        int iIntValue2 = 0;
        if (aid.length() <= 0 || strLIZ.length() <= 0) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aid);
            sb.append('_');
            sb.append(strLIZ);
            strRelease = StringBuilderCache.release(sb);
        }
        if (!this.LIZ.contains(strRelease)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterfrom);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("order", i);
            eventMapBuilderNewBuilder.appendParam("tab_name", "output");
            Long id = null;
            if (currentLabel.LJJLIIIJJIZ() && (coverTopLeftCornerLIZIZ3 = ProfileAwemeExtKt.LIZIZ(aweme, true)) != null) {
                source = coverTopLeftCornerLIZIZ3.getSource();
            } else {
                source = null;
            }
            eventMapBuilderNewBuilder.appendParam("biz_type", source);
            eventMapBuilderNewBuilder.appendParam("hint_type", LIZ(currentLabel));
            if (currentLabel.LJJLIIIJJIZ() && (coverTopLeftCornerLIZIZ2 = ProfileAwemeExtKt.LIZIZ(aweme, true)) != null) {
                title = coverTopLeftCornerLIZIZ2.getTitle();
            } else {
                title = null;
            }
            eventMapBuilderNewBuilder.appendParam("hint_content", title);
            if (currentLabel.LJJLIIIJJIZ() && (coverTopLeftCornerLIZIZ = ProfileAwemeExtKt.LIZIZ(aweme, true)) != null) {
                id = coverTopLeftCornerLIZIZ.getId();
            }
            eventMapBuilderNewBuilder.appendParam("hint_id", id);
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            CoverTopLeftCorner coverTopLeftCornerLIZIZ4 = ProfileAwemeExtKt.LIZIZ(aweme, true);
            if (coverTopLeftCornerLIZIZ4 == null || (bizLogExtra = coverTopLeftCornerLIZIZ4.getBizLogExtra()) == null) {
                bizLogExtra = "";
            }
            eventMapBuilderNewBuilder.appendParam("biz_log_extra", bizLogExtra);
            CreatorDiagnoseSturct creatorDiagnoseSturct = aweme.creatorDiagnose;
            if (creatorDiagnoseSturct != null && creatorDiagnoseSturct.getDiagnoseType() == 11) {
                Video video = aweme.getVideo();
                if (video != null && (cover2 = video.getCover()) != null && (height = cover2.getHeight()) != null) {
                    iIntValue = height.intValue();
                } else {
                    iIntValue = 0;
                }
                Video video2 = aweme.getVideo();
                if (video2 != null && (cover = video2.getCover()) != null && (width = cover.getWidth()) != null) {
                    iIntValue2 = width.intValue();
                }
                if (iIntValue2 >= iIntValue) {
                    str = "landscape";
                } else {
                    str = "portrait";
                }
                eventMapBuilderNewBuilder.appendParam("cover_shape", str);
                CreatorDiagnoseSturct creatorDiagnoseSturct2 = aweme.creatorDiagnose;
                if (creatorDiagnoseSturct2 != null && (bizData = creatorDiagnoseSturct2.getBizData()) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(bizData)) != null) {
                    int iOptInt = jSONObjectOrNull.optInt("evaluateType", -1);
                    if (iOptInt != 0) {
                        if (iOptInt == 1) {
                            str2 = "low";
                        }
                    } else {
                        str2 = "average";
                    }
                }
                eventMapBuilderNewBuilder.appendParam("detect_result", str2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_cover_left_top_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.RecorderMobRecorder", "com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.RecorderMobRecorder", "mobHomepageCoverLeftTopShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;Lcom/ss/android/ugc/aweme/profile/tab/adapter/awemelist/lefttop/ILeftTopLabel;)V", "0");
            this.LIZ.add(strRelease);
        }
    }
}
