package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.OutsideShareChannelModel;
import com.ss.android.ugc.aweme.share.QrCodeShareChannelModel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.improve.pkg.MixSharePackage;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20672815oB {
    public static ArrayList LIZ(int i) {
        OutsideShareChannelModel outsideShareChannelModel = new OutsideShareChannelModel(new WechatMomentChannel());
        Lazy<Map<String, String>> lazy = CommandSharePlatformChannel.g;
        outsideShareChannelModel.LJJIIJZLJL(C1094370eTY.LIZ(i));
        OutsideShareChannelModel outsideShareChannelModel2 = new OutsideShareChannelModel(new WechatChannel());
        outsideShareChannelModel2.LJJIIJZLJL(C1094370eTY.LIZ(i));
        OutsideShareChannelModel outsideShareChannelModel3 = new OutsideShareChannelModel(new QzoneChannel());
        outsideShareChannelModel3.LJJIIJZLJL(C1094370eTY.LIZ(i));
        OutsideShareChannelModel outsideShareChannelModel4 = new OutsideShareChannelModel(new QQChannel());
        outsideShareChannelModel4.LJJIIJZLJL(C1094370eTY.LIZ(i));
        OutsideShareChannelModel outsideShareChannelModel5 = new OutsideShareChannelModel(new WeiboChannel(null, null, 3, null));
        outsideShareChannelModel5.LJJIIJZLJL(C1094370eTY.LIZ(i));
        return CollectionsKt__CollectionsKt.arrayListOf(outsideShareChannelModel, outsideShareChannelModel2, outsideShareChannelModel3, outsideShareChannelModel4, outsideShareChannelModel5);
    }

    public static void LIZIZ(Activity activity, final MixStruct mixStruct, List list, final String enterFrom, final Bundle bundle) {
        String shareTitle;
        String shareDesc;
        String uid;
        String string;
        boolean z;
        long j;
        int i;
        String shareUrl;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (activity != null && mixStruct != null) {
            CrashlyticsWrapper.log("MixSharePackage", "shareMix");
            SharePackage.Builder builder = new SharePackage.Builder();
            ShareInfo shareInfo = mixStruct.shareInfo;
            String uid2 = null;
            if (shareInfo != null) {
                shareTitle = shareInfo.getShareTitle();
            } else {
                shareTitle = null;
            }
            String str = "";
            if (shareTitle == null) {
                shareTitle = "";
            }
            builder.LIZJ = shareTitle;
            ShareInfo shareInfo2 = mixStruct.shareInfo;
            if (shareInfo2 == null || (shareDesc = shareInfo2.getShareDesc()) == null) {
                shareDesc = "";
            }
            builder.LIZLLL = shareDesc;
            ShareInfo shareInfo3 = mixStruct.shareInfo;
            if (shareInfo3 != null && (shareUrl = shareInfo3.getShareUrl()) != null) {
                str = shareUrl;
            }
            builder.LJ = str;
            builder.itemType("mix");
            MixSharePackage mixSharePackage = new MixSharePackage(builder, mixStruct);
            Bundle extras = mixSharePackage.getExtras();
            extras.putString("schema_type", "24");
            extras.putString("panel_name", "share_3row_panel");
            extras.putString("app_name", activity.getString(R.string.app_name));
            User user = mixStruct.author;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            extras.putString("user_id", uid);
            extras.putSerializable("video_cover", mixStruct.cover);
            extras.putString("compilation_id", mixStruct.mixId);
            extras.putString("compilation_name", mixStruct.mixName);
            if (bundle != null) {
                string = bundle.getString("group_id");
            } else {
                string = null;
            }
            extras.putString("aid", string);
            extras.putString("enter_from", enterFrom);
            if (bundle != null) {
                z = bundle.getBoolean("use_new_style_landscape_share_panel");
            } else {
                z = false;
            }
            extras.putBoolean("use_new_style_landscape_share_panel", z);
            MixStatisStruct mixStatisStruct = mixStruct.statis;
            if (mixStatisStruct != null) {
                j = mixStatisStruct.playVV;
            } else {
                j = 0;
            }
            extras.putLong("view_count", j);
            C1326150kVO.LIZIZ(extras, list, 3);
            extras.putBundle("mix_share_extras", bundle);
            extras.putSerializable("mix_struct", mixStruct);
            if (bundle != null) {
                i = bundle.getInt("screen_orientation", 0);
            } else {
                i = 0;
            }
            if (i == 1) {
                CommonSharePanel.Builder builder2 = new CommonSharePanel.Builder(activity, mixSharePackage, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.15ok
                    @Override // X.InterfaceC1084240eDD
                    public final void LIZ(Context context, SharePackage sharePackage) {
                        C1091790ePO.LIZ(sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZIZ(Context context, SharePackage sharePackage) {
                        C1091790ePO.LIZJ(sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                        C1091790ePO.LIZIZ(this, sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void onChannelShare(String channelKey, boolean z2, SharePackage sharePackage, Context context) {
                        String uid3;
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onChannelShare key ");
                        sb.append(channelKey);
                        sb.append(" success ");
                        sb.append(z2);
                        CrashlyticsWrapper.log("MixSharePackage", StringBuilderCache.release(sb));
                        String str2 = enterFrom;
                        MixStruct mixStruct2 = mixStruct;
                        String str3 = mixStruct2.mixId;
                        User user2 = mixStruct2.author;
                        if (user2 != null) {
                            uid3 = user2.getUid();
                        } else {
                            uid3 = null;
                        }
                        MixEventExportExtensionKt.LIZLLL(str2, str3, uid3, bundle, MapsKt__MapsKt.hashMapOf(TuplesKt.to("platform", channelKey)), mixStruct);
                    }
                }, null, 24));
                builder2.setSchemaType(24);
                if (bundle != null && bundle.getBoolean("use_new_style_landscape_share_panel")) {
                    ShareDependService.LIZ.getClass();
                    ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(mixSharePackage, enterFrom, -1, null);
                    if (imChannelLJJJI != null) {
                        builder2.LIZIZ(imChannelLJJJI);
                    }
                    builder2.LJIIIIZZ = AFLambdaS382S0000000_24.get$arr$(130);
                }
                builder2.LIZJ(LIZ(builder2.LJI));
                builder2.LIZLLL(new BaseCopyAction() { // from class: X.15oC
                    @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        return R.drawable.__res_0x7f08592c;
                    }
                });
                User user2 = mixStruct.author;
                if (user2 != null) {
                    uid2 = user2.getUid();
                }
                if (!Intrinsics.areEqual(uid2, AccountProxyService.userService().getCurUserId())) {
                    builder2.LIZLLL(new AbstractC1085520eFH(mixStruct) { // from class: X.15oz
                        public final MixStruct b;

                        @Override // X.AbstractC1085520eFH, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            return R.drawable.__res_0x7f083371;
                        }

                        {
                            Intrinsics.checkNotNullParameter(mixStruct, "mix");
                            this.b = mixStruct;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void execute(Context context, SharePackage sharePackage) {
                            String uid3;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                            Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("report_type", "mix");
                            String str2 = this.b.mixId;
                            String str3 = "";
                            if (str2 == null) {
                                str2 = "";
                            }
                            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("object_id", str2);
                            User user3 = this.b.author;
                            if (user3 != null && (uid3 = user3.getUid()) != null) {
                                str3 = uid3;
                            }
                            ComplianceServiceProvider.reportService().LIZIZ(C1280360jJX.LIZIZ(context), builderAppendQueryParameter2.appendQueryParameter("owner_id", str3));
                        }
                    });
                }
                builder2.LJ = true;
                new CommonSharePanel(builder2).LIZ(AFLambdaS399S0000000_41.get$arr$(85));
                return;
            }
            CommonSharePanel.Builder builder3 = new CommonSharePanel.Builder(activity, mixSharePackage, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.15ol
                @Override // X.InterfaceC1084240eDD
                public final void LIZ(Context context, SharePackage sharePackage) {
                    C1091790ePO.LIZ(sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZIZ(Context context, SharePackage sharePackage) {
                    C1091790ePO.LIZJ(sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                    C1091790ePO.LIZIZ(this, sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void onChannelShare(String channelKey, boolean z2, SharePackage sharePackage, Context context) {
                    String uid3;
                    Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onChannelShare key ");
                    sb.append(channelKey);
                    sb.append(" success ");
                    sb.append(z2);
                    CrashlyticsWrapper.log("MixSharePackage", StringBuilderCache.release(sb));
                    String str2 = enterFrom;
                    MixStruct mixStruct2 = mixStruct;
                    String str3 = mixStruct2.mixId;
                    User user3 = mixStruct2.author;
                    if (user3 != null) {
                        uid3 = user3.getUid();
                    } else {
                        uid3 = null;
                    }
                    MixEventExportExtensionKt.LIZLLL(str2, str3, uid3, bundle, MapsKt__MapsKt.hashMapOf(TuplesKt.to("platform", channelKey)), mixStruct);
                }
            }, null, 24));
            builder3.setSchemaType(24);
            ShareDependService.LIZ.getClass();
            ImChannel imChannelLJJJI2 = C1081320e8V.LIZ().LJJJI(mixSharePackage, enterFrom, -1, null);
            if (imChannelLJJJI2 != null) {
                builder3.LIZIZ(imChannelLJJJI2);
            }
            builder3.LIZJ(LIZ(builder3.LJI));
            int i2 = builder3.LJI;
            ShareChannelModel[] shareChannelModelArr = new ShareChannelModel[2];
            Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
            ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(i2);
            if (shareLinkParamsLIZ == null) {
                shareLinkParamsLIZ = new ShareLinkParams();
            }
            shareChannelModelArr[0] = new LinkShareChannelModel(shareLinkParamsLIZ);
            Lazy<Map<String, String>> lazy2 = QrCodeSharePlatformAction.f;
            shareChannelModelArr[1] = new QrCodeShareChannelModel(C1094350eTW.LIZ(i2));
            builder3.LJ(CollectionsKt__CollectionsKt.arrayListOf(shareChannelModelArr));
            User user3 = mixStruct.author;
            if (user3 != null) {
                uid2 = user3.getUid();
            }
            if (!Intrinsics.areEqual(uid2, AccountProxyService.userService().getCurUserId())) {
                builder3.LIZLLL(new AbstractC1085520eFH(mixStruct) { // from class: X.15p0
                    public final MixStruct b;

                    {
                        Intrinsics.checkNotNullParameter(mixStruct, "mix");
                        this.b = mixStruct;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage) {
                        String uid3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("report_type", "mix");
                        String str2 = this.b.mixId;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("object_id", str2);
                        User user4 = this.b.author;
                        if (user4 != null && (uid3 = user4.getUid()) != null) {
                            str3 = uid3;
                        }
                        ComplianceServiceProvider.reportService().LIZIZ(C1280360jJX.LIZIZ(context), builderAppendQueryParameter2.appendQueryParameter("owner_id", str3));
                    }
                });
            }
            new CommonSharePanel(builder3).LIZ(AFLambdaS399S0000000_41.get$arr$(86));
        }
    }
}
