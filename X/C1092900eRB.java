package X;

import Y.AConsumerS111S0100000_24;
import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.DislikeRequest;
import com.ss.android.ugc.aweme.dsp.common.api.LunaApi;
import com.ss.android.ugc.aweme.dsp.settings.MiniLunaShareUrlSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.miniluna.share.DisLikeIconType;
import com.ss.android.ugc.aweme.miniluna.share.ShareDouyinInfo;
import com.ss.android.ugc.aweme.miniluna.share.ShareItemType;
import com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareChannelModel;
import com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareDailyChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.config.ShareLinkConfig;
import com.ss.android.ugc.aweme.share.improve.UniversalConfigKt;
import com.ss.android.ugc.aweme.share.improve.channel.CreateGroupShareChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092900eRB {
    public static void LIZ(ArrayList arrayList, InterfaceC1088230eJe interfaceC1088230eJe) {
        arrayList.add(new LunaShareChannelModel(interfaceC1088230eJe));
    }

    @JvmStatic
    public static MiniLunaSharePackage LIZIZ(Context context, String itemType, Aweme aweme, String str, C1092940eRF lunaShareInfo, IImShareCallback iImShareCallback) {
        int iIntValue;
        String str2;
        String str3;
        String str4;
        int iIntValue2;
        String value;
        int iIntValue3;
        String str5;
        String str6;
        Integer num;
        String str7;
        String str8;
        Integer num2;
        Intrinsics.checkNotNullParameter(lunaShareInfo, "lunaShareInfo");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(context, "context");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType(itemType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(lunaShareInfo.LIZ.LIZ);
        sb.append('_');
        C1092930eRE c1092930eRE = lunaShareInfo.LIZIZ;
        boolean z = false;
        if (c1092930eRE != null && (num2 = c1092930eRE.LIZLLL) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        sb.append(iIntValue);
        builder.LIZIZ = StringBuilderCache.release(sb);
        C1092960eRH c1092960eRH = lunaShareInfo.LIZJ;
        if (c1092960eRH != null && (str8 = c1092960eRH.LIZ) != null) {
            builder.LJ = str8;
        }
        C1092960eRH c1092960eRH2 = lunaShareInfo.LIZJ;
        if (c1092960eRH2 != null && (str7 = c1092960eRH2.LIZJ) != null) {
            builder.LIZLLL = str7;
        }
        MiniLunaSharePackage miniLunaSharePackage = new MiniLunaSharePackage(lunaShareInfo, aweme, iImShareCallback, builder);
        miniLunaSharePackage.getExtras().putString("app_name", context.getString(R.string.app_name));
        miniLunaSharePackage.getExtras().putString("music_id", lunaShareInfo.LIZ.LIZ);
        Bundle extras = miniLunaSharePackage.getExtras();
        C1092930eRE c1092930eRE2 = lunaShareInfo.LIZIZ;
        String storyMusicId = null;
        if (c1092930eRE2 != null) {
            str2 = c1092930eRE2.LIZ;
        } else {
            str2 = null;
        }
        extras.putString("music_name", str2);
        Bundle extras2 = miniLunaSharePackage.getExtras();
        C1092930eRE c1092930eRE3 = lunaShareInfo.LIZIZ;
        if (c1092930eRE3 != null) {
            str3 = c1092930eRE3.LIZIZ;
        } else {
            str3 = null;
        }
        extras2.putString("music_author_name", str3);
        Bundle extras3 = miniLunaSharePackage.getExtras();
        C1092930eRE c1092930eRE4 = lunaShareInfo.LIZIZ;
        if (c1092930eRE4 != null) {
            str4 = c1092930eRE4.LIZJ;
        } else {
            str4 = null;
        }
        extras3.putString("thumb_url", str4);
        Bundle extras4 = miniLunaSharePackage.getExtras();
        C1092930eRE c1092930eRE5 = lunaShareInfo.LIZIZ;
        if (c1092930eRE5 != null && (num = c1092930eRE5.LIZLLL) != null) {
            iIntValue2 = num.intValue();
        } else {
            iIntValue2 = 0;
        }
        extras4.putInt("music_msg_type", iIntValue2);
        Bundle extras5 = miniLunaSharePackage.getExtras();
        ShareItemType shareItemType = lunaShareInfo.LIZ.LIZIZ;
        if (shareItemType != null) {
            value = shareItemType.getValue();
        } else {
            value = null;
        }
        extras5.putString("music_share_type", value);
        Bundle extras6 = miniLunaSharePackage.getExtras();
        Integer num3 = lunaShareInfo.LIZ.LIZJ;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        extras6.putInt("music_event_bus_id", iIntValue3);
        Bundle extras7 = miniLunaSharePackage.getExtras();
        ShareDouyinInfo shareDouyinInfo = lunaShareInfo.LIZLLL;
        if (shareDouyinInfo != null) {
            storyMusicId = shareDouyinInfo.getStoryMusicId();
        }
        extras7.putBoolean("music_can_share_daily", !Intrinsics.areEqual(storyMusicId, "0"));
        miniLunaSharePackage.getExtras().putString("panel_name", "share_2row_panel");
        miniLunaSharePackage.getExtras().putString("schema_type", "57");
        Bundle extras8 = miniLunaSharePackage.getExtras();
        String str9 = "";
        if (!Intrinsics.areEqual(str, "mini_luna")) {
            str5 = "";
        } else {
            str5 = "music_qs";
        }
        extras8.putString("share_to_story_type", str5);
        if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLZ()) {
            miniLunaSharePackage.getExtras().putString("enter_from", "mini_luna_share");
        }
        HashMap map = new HashMap();
        if (aweme != null) {
            map.put("music_card_with_aweme", ProfileManager.VERSION);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            map.put("aid", aid);
            Bundle extras9 = miniLunaSharePackage.getExtras();
            MusicCardInfo musicCardInfo = aweme.musicCardInfo;
            if (musicCardInfo == null || (str6 = musicCardInfo.songId) == null) {
                str6 = "";
            }
            extras9.putString("meta_song_id", str6);
            miniLunaSharePackage.getExtras().putString("author_id", aweme.getAuthorUid());
            miniLunaSharePackage.getExtras().putString("enter_from", str);
            Bundle extras10 = miniLunaSharePackage.getExtras();
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            extras10.putString("item_id_string", aid2);
            miniLunaSharePackage.getExtras().putString("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            miniLunaSharePackage.getExtras().putInt("aweme_type", aweme.getAwemeType());
            Bundle extras11 = miniLunaSharePackage.getExtras();
            String aid3 = aweme.getAid();
            if (aid3 != null) {
                str9 = aid3;
            }
            extras11.putString("aid", str9);
            miniLunaSharePackage.getExtras().putBoolean("isFamiliar", aweme.isFamiliar());
            Bundle extras12 = miniLunaSharePackage.getExtras();
            if (MusicCardExtKt.LIZIZ(aweme) && miniLunaSharePackage.c == null) {
                z = true;
            }
            extras12.putBoolean("report_music_card_share", z);
            if (C1073000dv5.LIZJ(aweme)) {
                miniLunaSharePackage.getExtras().putString("share_to_story_type", "music_card");
                miniLunaSharePackage.getExtras().putString("is_music_card", ProfileManager.VERSION);
            }
        }
        if (str != null) {
            miniLunaSharePackage.getExtras().putString(ExtraKey.enterFrom.getValue(), str);
            map.put("enter_from", str);
        }
        miniLunaSharePackage.getExtras().putSerializable("biz_report_params", map);
        return miniLunaSharePackage;
    }

    public static CommonShareDialogPanel LIZJ(FragmentActivity activity, Fragment fragment, String itemType, Aweme aweme, String str, C1092940eRF lunaPageShareInfo, InterfaceC1084240eDD interfaceC1084240eDD, IImShareCallback iImShareCallback) {
        C1084170eD6 c1084170eD6;
        C1092940eRF c1092940eRF;
        MiniLunaSharePackage miniLunaSharePackage;
        C1092940eRF c1092940eRF2;
        C1093000eRL c1093000eRL;
        MiniLunaSharePackage miniLunaSharePackage2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(lunaPageShareInfo, "lunaPageShareInfo");
        MiniLunaSharePackage sharePackage = LIZIZ(activity, itemType, aweme, str, lunaPageShareInfo, iImShareCallback);
        C1082910eB4 c1082910eB4 = new C1082910eB4(sharePackage, aweme, iImShareCallback);
        DisLikeIconType disLikeIconType = null;
        if (interfaceC1084240eDD != null) {
            c1084170eD6 = new C1084170eD6(interfaceC1084240eDD, sharePackage, activity);
        } else {
            c1084170eD6 = null;
        }
        c1082910eB4.LJI = c1084170eD6;
        C1087030eHi c1087030eHi = new C1087030eHi();
        UniversalConfigKt.injectUniversal(c1087030eHi, activity);
        c1087030eHi.LJIIIIZZ = R.string.__res_0x7f1181c2;
        AFLambdaS322S0000000_24 condition = AFLambdaS322S0000000_24.get$arr$(593);
        Intrinsics.checkNotNullParameter(condition, "condition");
        c1087030eHi.LJIILJJIL = condition;
        c1087030eHi.LJIIJ = true;
        c1087030eHi.LJIIZILJ = 57;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        c1087030eHi.LJIIIZ = sharePackage;
        if (interfaceC1084240eDD != null) {
            c1087030eHi.LJIIJJI = interfaceC1084240eDD;
        }
        if (iImShareCallback != null) {
            c1087030eHi.LJIILIIL = iImShareCallback;
        }
        C1086920eHX c1086920eHXLJ = c1087030eHi.LJ();
        Map<String, List<ShareChannelModel>> map = c1086920eHXLJ.LJIIZILJ;
        C0CZB c0czb = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        ArrayList arrayList = new ArrayList();
        IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
        SharePackage sharePackageLIZIZ = c1082910eB4.LIZIZ();
        if ((sharePackageLIZIZ instanceof MiniLunaSharePackage) && (miniLunaSharePackage2 = (MiniLunaSharePackage) sharePackageLIZIZ) != null) {
            c1092940eRF = miniLunaSharePackage2.a;
        } else {
            c1092940eRF = null;
        }
        if (Intrinsics.areEqual(itemType, "music_card")) {
            ShareChannelModel shareChannelModelLIZJ = iShareFeedServiceLJJI.LIZJ("familiar_recommend");
            if (shareChannelModelLIZJ != null) {
                shareChannelModelLIZJ.LJ(ChannelUiKey.COMMON_FULL_TYPE.getKey());
                arrayList.add(shareChannelModelLIZJ);
            }
            if (c1092940eRF != null && c1092940eRF.LIZ.LIZIZ == ShareItemType.Track) {
                LIZ(arrayList, new LunaShareDailyChannel(itemType));
            }
        } else {
            if (c1092940eRF != null && c1092940eRF.LIZ.LIZIZ == ShareItemType.Track) {
                LIZ(arrayList, new LunaShareDailyChannel(null));
            }
            ShareChannelModel shareChannelModelLIZJ2 = iShareFeedServiceLJJI.LIZJ("familiar_recommend");
            if (shareChannelModelLIZJ2 != null) {
                arrayList.add(shareChannelModelLIZJ2);
            }
        }
        LIZ(arrayList, new InterfaceC1088230eJe() { // from class: X.0eRs
            @Override // X.InterfaceC1088230eJe
            public final void LIZJ(LunaShareChannelModel lunaShareChannelModel) {
            }

            @Override // X.InterfaceC1088230eJe
            public final boolean LIZLLL(LunaShareChannelModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return true;
            }

            @Override // X.InterfaceC1088230eJe
            public final ChannelUiKey LIZ() {
                return ChannelUiKey.COMMON_HOR_TYPE;
            }

            @Override // X.InterfaceC1088230eJe
            public final ChannelKey LJFF() {
                return ChannelKey.copyLink;
            }

            @Override // X.InterfaceC1088230eJe
            public final ShareChannelModel LIZIZ() {
                return ShareFeedImpl.LJJI().LIZJ("copy");
            }

            @Override // X.InterfaceC1088230eJe
            public final String LJI() {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11804e);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.InterfaceC1088230eJe
            public final C1088200eJb LJII() {
                return new C1088200eJb(R.drawable.__res_0x7f082d69, Integer.valueOf(R.color.__res_0x7f06028a), Integer.valueOf(R.color.__res_0x7f060289), 8);
            }

            @Override // X.InterfaceC1088230eJe
            public final boolean LJ(LunaShareChannelModel model) {
                MiniLunaSharePackage miniLunaSharePackage3;
                String str2;
                String str3;
                String str4;
                String str5;
                Intrinsics.checkNotNullParameter(model, "model");
                FragmentActivity activity2 = model.getActivity();
                SharePackage sharePackageLJJ = model.LJJ();
                if (sharePackageLJJ instanceof MiniLunaSharePackage) {
                    miniLunaSharePackage3 = (MiniLunaSharePackage) sharePackageLJJ;
                } else {
                    miniLunaSharePackage3 = null;
                }
                if (miniLunaSharePackage3 == null) {
                    return false;
                }
                Aweme aweme2 = miniLunaSharePackage3.b;
                if (aweme2 != null && MusicCardExtKt.LIZIZ(aweme2)) {
                    C1092960eRH c1092960eRH = miniLunaSharePackage3.a.LIZJ;
                    if (c1092960eRH == null || (str4 = c1092960eRH.LIZIZ) == null || (str5 = c1092960eRH.LIZJ) == null) {
                        return false;
                    }
                    IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
                    C20671215nv c20671215nv = new C20671215nv();
                    c20671215nv.LIZ = str4;
                    c20671215nv.LJFF = 57;
                    c20671215nv.LJIIIIZZ = str5;
                    c20671215nv.LIZLLL = "aweme";
                    c20671215nv.LJIILLIIL = miniLunaSharePackage3.getIdentifier();
                    String string = miniLunaSharePackage3.getExtras().getString("enter_from", "");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    c20671215nv.LIZ(string);
                    iShareUtilServiceLJJJLIIL.LJJIIJ(new ShareLinkConfig(c20671215nv), activity2, AFLambdaS382S0000000_24.get$arr$(109));
                } else {
                    C1092960eRH c1092960eRH2 = miniLunaSharePackage3.a.LIZJ;
                    if (c1092960eRH2 == null || (str2 = c1092960eRH2.LIZ) == null || (str3 = c1092960eRH2.LIZJ) == null) {
                        return false;
                    }
                    UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str3);
                    sb.append("..");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append(str2);
                    ClipData clipDataNewPlainText = ClipData.newPlainText(strRelease, StringBuilderCache.release(sb2));
                    Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
                    UGClipboardUtils.LIZJ(uGClipboardUtils, clipDataNewPlainText, TokenCert.Companion.with("bpea-mini_luna_clipboard"), 2);
                    DuxToast.showText(activity2, activity2.getString(R.string.__res_0x7f111f2b));
                }
                return true;
            }
        });
        if (c1092940eRF != null && c1092940eRF.LJ != null) {
            LIZ(arrayList, new InterfaceC1088230eJe() { // from class: X.0eRD
                @Override // X.InterfaceC1088230eJe
                public final void LIZJ(LunaShareChannelModel lunaShareChannelModel) {
                }

                @Override // X.InterfaceC1088230eJe
                public final boolean LIZLLL(LunaShareChannelModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    return true;
                }

                @Override // X.InterfaceC1088230eJe
                public final ChannelUiKey LIZ() {
                    return ChannelUiKey.COMMON_HOR_TYPE;
                }

                @Override // X.InterfaceC1088230eJe
                public final ChannelKey LJFF() {
                    return ChannelKey.lunaReport;
                }

                @Override // X.InterfaceC1088230eJe
                public final ShareChannelModel LIZIZ() {
                    return ShareFeedImpl.LJJI().LIZJ("report");
                }

                @Override // X.InterfaceC1088230eJe
                public final String LJI() {
                    String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f117601);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                    return strLJFF;
                }

                @Override // X.InterfaceC1088230eJe
                public final C1088200eJb LJII() {
                    return new C1088200eJb(R.drawable.__res_0x7f083011, Integer.valueOf(R.color.__res_0x7f06028a), Integer.valueOf(R.color.__res_0x7f060289), 8);
                }

                @Override // X.InterfaceC1088230eJe
                public final boolean LJ(LunaShareChannelModel model) {
                    MiniLunaSharePackage miniLunaSharePackage3;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    Intrinsics.checkNotNullParameter(model, "model");
                    FragmentActivity activity2 = model.getActivity();
                    if (activity2 == null) {
                        return false;
                    }
                    SharePackage sharePackageLJJ = model.LJJ();
                    String str6 = null;
                    if (!(sharePackageLJJ instanceof MiniLunaSharePackage) || (miniLunaSharePackage3 = (MiniLunaSharePackage) sharePackageLJJ) == null) {
                        return false;
                    }
                    if (AccountProxyService.userService().isLogin()) {
                        Uri.Builder builderBuildUpon = Uri.parse("aweme://webview?awe_falcon=sh&should_full_screen=1").buildUpon();
                        if (miniLunaSharePackage3.a.LIZ.LIZIZ == ShareItemType.UgcVideo) {
                            str2 = ((C1092970eRI) MiniLunaShareUrlSettings.LIZIZ.getValue()).LIZJ;
                        } else {
                            str2 = ((C1092970eRI) MiniLunaShareUrlSettings.LIZIZ.getValue()).LIZIZ;
                        }
                        Uri.Builder builderBuildUpon2 = Uri.parse(str2).buildUpon();
                        C1092950eRG c1092950eRG = miniLunaSharePackage3.a.LJ;
                        if (c1092950eRG != null) {
                            str3 = c1092950eRG.LIZ;
                        } else {
                            str3 = null;
                        }
                        builderBuildUpon2.appendQueryParameter("object_id", str3);
                        C1092950eRG c1092950eRG2 = miniLunaSharePackage3.a.LJ;
                        if (c1092950eRG2 != null) {
                            str4 = c1092950eRG2.LIZIZ;
                        } else {
                            str4 = null;
                        }
                        builderBuildUpon2.appendQueryParameter("owner_id", str4);
                        C1092950eRG c1092950eRG3 = miniLunaSharePackage3.a.LJ;
                        if (c1092950eRG3 != null) {
                            str5 = c1092950eRG3.LIZJ;
                        } else {
                            str5 = null;
                        }
                        builderBuildUpon2.appendQueryParameter("enter_from", str5);
                        C1092950eRG c1092950eRG4 = miniLunaSharePackage3.a.LJ;
                        if (c1092950eRG4 != null) {
                            str6 = c1092950eRG4.LIZLLL;
                        }
                        builderBuildUpon2.appendQueryParameter("luna_music_owners", str6);
                        String string = builderBuildUpon2.build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        builderBuildUpon.appendQueryParameter("url", string);
                        String string2 = builderBuildUpon.build().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        SmartRouter.buildRoute(activity2, string2).open();
                        return true;
                    }
                    C2018307og.LIZ(activity2, null);
                    return true;
                }
            });
        }
        ShareChannelModel shareChannelModelLIZJ3 = iShareFeedServiceLJJI.LIZJ("chat_merge");
        if (shareChannelModelLIZJ3 != null) {
            arrayList.add(shareChannelModelLIZJ3);
        }
        LIZ(arrayList, new InterfaceC1088230eJe() { // from class: X.0eIl
            @Override // X.InterfaceC1088230eJe
            public final void LIZJ(LunaShareChannelModel lunaShareChannelModel) {
            }

            @Override // X.InterfaceC1088230eJe
            public final boolean LIZLLL(LunaShareChannelModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return true;
            }

            @Override // X.InterfaceC1088230eJe
            public final String LJI() {
                return "建群分享";
            }

            @Override // X.InterfaceC1088230eJe
            public final ChannelUiKey LIZ() {
                return ChannelUiKey.COMMON_HOR_TYPE;
            }

            @Override // X.InterfaceC1088230eJe
            public final ChannelKey LJFF() {
                return ChannelKey.lunaCreateGroup;
            }

            @Override // X.InterfaceC1088230eJe
            public final ShareChannelModel LIZIZ() {
                return ShareFeedImpl.LJJI().LIZJ("create_group_share");
            }

            @Override // X.InterfaceC1088230eJe
            public final C1088200eJb LJII() {
                return new C1088200eJb(R.drawable.__res_0x7f082b57, Integer.valueOf(R.color.__res_0x7f06028a), Integer.valueOf(R.color.__res_0x7f060289), 8);
            }

            @Override // X.InterfaceC1088230eJe
            public final boolean LJ(LunaShareChannelModel model) {
                CreateGroupShareChannel createGroupShareChannel;
                Intrinsics.checkNotNullParameter(model, "model");
                SharePackage sharePackageLJJ = model.LJJ();
                AbstractC20673315oG abstractC20673315oGSelectContent = null;
                if (sharePackageLJJ != null) {
                    createGroupShareChannel = new CreateGroupShareChannel(sharePackageLJJ, null, null);
                    SharePackage sharePackageLJJ2 = model.LJJ();
                    if (sharePackageLJJ2 != null) {
                        abstractC20673315oGSelectContent = sharePackageLJJ2.selectContent(createGroupShareChannel);
                    }
                } else {
                    createGroupShareChannel = null;
                }
                FragmentActivity activity2 = model.getActivity();
                if (abstractC20673315oGSelectContent != null && createGroupShareChannel != null) {
                    createGroupShareChannel.LJI(activity2, abstractC20673315oGSelectContent);
                    return true;
                }
                return true;
            }
        });
        SharePackage sharePackageLIZIZ2 = c1082910eB4.LIZIZ();
        if ((sharePackageLIZIZ2 instanceof MiniLunaSharePackage) && (miniLunaSharePackage = (MiniLunaSharePackage) sharePackageLIZIZ2) != null && (c1092940eRF2 = miniLunaSharePackage.a) != null && (c1093000eRL = c1092940eRF2.LJFF) != null) {
            disLikeIconType = c1093000eRL.LIZLLL;
        }
        if (disLikeIconType == DisLikeIconType.MUSIC_CARD) {
            ShareChannelModel shareChannelModelLIZJ4 = iShareFeedServiceLJJI.LIZJ("dislike");
            if (shareChannelModelLIZJ4 != null) {
                arrayList.add(shareChannelModelLIZJ4);
            }
        } else {
            LIZ(arrayList, new InterfaceC1088230eJe() { // from class: X.0eRK
                @Override // X.InterfaceC1088230eJe
                public final void LIZJ(LunaShareChannelModel lunaShareChannelModel) {
                }

                @Override // X.InterfaceC1088230eJe
                public final boolean LIZLLL(LunaShareChannelModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    return true;
                }

                @Override // X.InterfaceC1088230eJe
                public final ChannelUiKey LIZ() {
                    return ChannelUiKey.COMMON_HOR_TYPE;
                }

                @Override // X.InterfaceC1088230eJe
                public final ChannelKey LJFF() {
                    return ChannelKey.lunaDislike;
                }

                @Override // X.InterfaceC1088230eJe
                public final ShareChannelModel LIZIZ() {
                    return ShareFeedImpl.LJJI().LIZJ("dislike");
                }

                @Override // X.InterfaceC1088230eJe
                public final String LJI() {
                    C1085170eEi c1085170eEi = C1085160eEh.LIZ;
                    return C1085160eEh.LIZ.LIZIZ();
                }

                @Override // X.InterfaceC1088230eJe
                public final C1088200eJb LJII() {
                    return new C1088200eJb(C1085160eEh.LIZIZ(), Integer.valueOf(R.color.__res_0x7f0601ae), Integer.valueOf(R.color.__res_0x7f0601ad), 8);
                }

                @Override // X.InterfaceC1088230eJe
                public final boolean LJ(LunaShareChannelModel model) {
                    C1092940eRF c1092940eRF3;
                    C1092910eRC c1092910eRC;
                    String str2;
                    List<String> list;
                    Integer num;
                    MiniLunaSharePackage miniLunaSharePackage3;
                    Intrinsics.checkNotNullParameter(model, "model");
                    FragmentActivity activity2 = model.getActivity();
                    if (activity2 == null) {
                        return false;
                    }
                    SharePackage sharePackageLJJ = model.LJJ();
                    Integer numValueOf = null;
                    if ((sharePackageLJJ instanceof MiniLunaSharePackage) && (miniLunaSharePackage3 = (MiniLunaSharePackage) sharePackageLJJ) != null) {
                        c1092940eRF3 = miniLunaSharePackage3.a;
                    } else {
                        c1092940eRF3 = null;
                    }
                    DuxToast.showText(activity2, "反馈成功");
                    if (c1092940eRF3 != null && (c1092910eRC = c1092940eRF3.LIZ) != null && (str2 = c1092910eRC.LIZ) != null) {
                        C1093000eRL c1093000eRL2 = c1092940eRF3.LJFF;
                        if (c1093000eRL2 != null) {
                            list = c1093000eRL2.LIZ;
                            num = c1093000eRL2.LIZIZ;
                            numValueOf = Integer.valueOf(c1093000eRL2.LIZJ);
                        } else {
                            list = null;
                            num = null;
                        }
                        LunaApi.LIZ.getClass();
                        RxExtKt.io2main(C2198161Atn.LIZIZ.dislike(new DislikeRequest(str2, list, num, numValueOf))).subscribe(new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(110), 54), new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(111), 54));
                        return true;
                    }
                    return true;
                }
            });
        }
        LIZ(arrayList, new InterfaceC1088230eJe() { // from class: X.0eRJ
            @Override // X.InterfaceC1088230eJe
            public final void LIZJ(LunaShareChannelModel lunaShareChannelModel) {
            }

            @Override // X.InterfaceC1088230eJe
            public final boolean LIZLLL(LunaShareChannelModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return true;
            }

            @Override // X.InterfaceC1088230eJe
            public final ChannelUiKey LIZ() {
                return ChannelUiKey.COMMON_HOR_TYPE;
            }

            @Override // X.InterfaceC1088230eJe
            public final ChannelKey LJFF() {
                return ChannelKey.lunaFeedback;
            }

            @Override // X.InterfaceC1088230eJe
            public final ShareChannelModel LIZIZ() {
                return ShareFeedImpl.LJJI().LIZJ("video_feedback");
            }

            @Override // X.InterfaceC1088230eJe
            public final String LJI() {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116745);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                return strLJFF;
            }

            @Override // X.InterfaceC1088230eJe
            public final C1088200eJb LJII() {
                return new C1088200eJb(R.drawable.__res_0x7f082bfa, Integer.valueOf(R.color.__res_0x7f06028a), Integer.valueOf(R.color.__res_0x7f060289), 8);
            }

            /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
            @Override // X.InterfaceC1088230eJe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJ(com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareChannelModel r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "model"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    androidx.fragment.app.FragmentActivity r3 = r8.getActivity()
                    if (r3 != 0) goto Ld
                    r0 = 0
                    return r0
                Ld:
                    com.ss.android.ugc.aweme.sharer.ui.SharePackage r1 = r8.LJJ()
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage
                    r6 = 0
                    if (r0 == 0) goto L1c
                    com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage r1 = (com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage) r1
                    if (r1 == 0) goto L1c
                    X.0eRF r6 = r1.a
                L1c:
                    java.lang.String r0 = "aweme://webview/"
                    android.net.Uri r0 = android.net.Uri.parse(r0)
                    android.net.Uri$Builder r4 = r0.buildUpon()
                    java.lang.String r1 = "hide_nav_bar"
                    java.lang.String r0 = "1"
                    r4.appendQueryParameter(r1, r0)
                    java.lang.String r1 = "status_bar_color"
                    java.lang.String r0 = "121212"
                    r4.appendQueryParameter(r1, r0)
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.dsp.settings.MiniLunaShareUrlSettings.LIZIZ
                    java.lang.Object r0 = r0.getValue()
                    X.0eRI r0 = (X.C1092970eRI) r0
                    java.lang.String r0 = r0.LIZ
                    android.net.Uri r0 = android.net.Uri.parse(r0)
                    android.net.Uri$Builder r5 = r0.buildUpon()
                    java.lang.String r2 = ""
                    if (r6 == 0) goto L58
                    X.0eRM r0 = r6.LJI
                    if (r0 == 0) goto L58
                    com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.FeedbackEntrance r0 = r0.LIZ
                    if (r0 == 0) goto L58
                    java.lang.String r1 = r0.getValue()
                    if (r1 != 0) goto L59
                L58:
                    r1 = r2
                L59:
                    java.lang.String r0 = "type"
                    r5.appendQueryParameter(r0, r1)
                    if (r6 == 0) goto L68
                    X.0eRC r0 = r6.LIZ
                    if (r0 == 0) goto L68
                    java.lang.String r1 = r0.LIZ
                    if (r1 != 0) goto L69
                L68:
                    r1 = r2
                L69:
                    java.lang.String r0 = "id"
                    r5.appendQueryParameter(r0, r1)
                    if (r6 == 0) goto L92
                    X.0eRM r0 = r6.LJI
                    if (r0 == 0) goto L7d
                    java.lang.String r1 = r0.LIZIZ
                    if (r1 == 0) goto L7d
                    java.lang.String r0 = "lyric_id"
                    r5.appendQueryParameter(r0, r1)
                L7d:
                    X.0eRM r0 = r6.LJI
                    if (r0 == 0) goto L8a
                    java.lang.String r1 = r0.LIZJ
                    if (r1 == 0) goto L8a
                    java.lang.String r0 = "lyric_trans_id"
                    r5.appendQueryParameter(r0, r1)
                L8a:
                    X.0eRM r0 = r6.LJI
                    if (r0 == 0) goto L92
                    java.lang.String r1 = r0.LIZLLL
                    if (r1 != 0) goto L93
                L92:
                    r1 = r2
                L93:
                    java.lang.String r0 = "queue_id"
                    r5.appendQueryParameter(r0, r1)
                    if (r6 == 0) goto La2
                    X.0eRM r0 = r6.LJI
                    if (r0 == 0) goto La2
                    java.lang.String r1 = r0.LJ
                    if (r1 != 0) goto La3
                La2:
                    r1 = r2
                La3:
                    java.lang.String r0 = "queue_type"
                    r5.appendQueryParameter(r0, r1)
                    if (r6 == 0) goto Lb9
                    X.0eRM r0 = r6.LJI
                    if (r0 == 0) goto Lb9
                    com.ss.android.ugc.aweme.miniluna.share.FeedbackPageFrom r0 = r0.LJFF
                    if (r0 == 0) goto Lb9
                    java.lang.String r0 = r0.getLogValue()
                    if (r0 == 0) goto Lb9
                    r2 = r0
                Lb9:
                    java.lang.String r0 = "page_from"
                    r5.appendQueryParameter(r0, r2)
                    java.lang.String r2 = r5.toString()
                    java.lang.String r1 = "toString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
                    java.lang.String r0 = "url"
                    r4.appendQueryParameter(r0, r2)
                    java.lang.String r0 = r4.toString()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                    com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r3, r0)
                    r0.open()
                    r0 = 1
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1092980eRJ.LJ(com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareChannelModel):boolean");
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ShareChannelModel shareChannelModel = (ShareChannelModel) it.next();
            SceneType sceneType = SceneType.miniLuna;
            shareChannelModel.getClass();
            Intrinsics.checkNotNullParameter(sceneType, "<set-?>");
            shareChannelModel.k = sceneType;
            shareChannelModel.d = c0czb;
            shareChannelModel.p = c1082910eB4;
            shareChannelModel.a = activity;
            shareChannelModel.b = fragment;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((AbstractC1069140dor) next).LJI()) {
                arrayList2.add(next);
            }
        }
        map.put("channels", CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
        SocialCoreModel socialCoreModel = new SocialCoreModel();
        SceneType sceneType2 = SceneType.miniLuna;
        Intrinsics.checkNotNullParameter(sceneType2, "<set-?>");
        socialCoreModel.k = sceneType2;
        socialCoreModel.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        socialCoreModel.p = c1082910eB4;
        socialCoreModel.a = activity;
        socialCoreModel.b = fragment;
        c1086920eHXLJ.LJIJ = socialCoreModel;
        C1069150dos c1069150dosLIZLLL = ShareFeedImpl.LJJI().LIZLLL(c1086920eHXLJ);
        c1069150dosLIZLLL.f = fragment;
        c1069150dosLIZLLL.n = c1086920eHXLJ;
        CommonShareDialogPanel commonShareDialogPanel = new CommonShareDialogPanel(activity, null, C2256571DDw.LIZIZ.LJIIIIZZ(R.style.__res_0x7f120718, false), false);
        commonShareDialogPanel.init(c1069150dosLIZLLL, 3);
        c1069150dosLIZLLL.l = c1082910eB4;
        c1082910eB4.LJIIIZ = commonShareDialogPanel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share packcge is ");
        sb.append(sharePackage);
        sb.append(", model is ");
        sb.append(c1069150dosLIZLLL);
        sb.append(", dialog is ");
        sb.append(commonShareDialogPanel);
        sb.append(", config is ");
        sb.append(c1086920eHXLJ);
        ALog.i("MiniLunaSharePackage", StringBuilderCache.release(sb));
        AbsFragmentInfer absFragmentInfer = new AbsFragmentInfer();
        commonShareDialogPanel.setDiaFragment(absFragmentInfer);
        absFragmentInfer.setDialog(commonShareDialogPanel);
        absFragmentInfer.setIsNeedCloseByConfigChange(C2256571DDw.LIZIZ.LJIILL(commonShareDialogPanel));
        absFragmentInfer.init(activity, fragment, new ALambdaS908S0100000_24(c1082910eB4, 631));
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        absFragmentInfer.show(supportFragmentManager, "MINI_LUNA_SHARE_PANEL");
        return commonShareDialogPanel;
    }
}
