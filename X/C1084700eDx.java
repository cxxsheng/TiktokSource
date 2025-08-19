package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hubble.api.ab.HubbleAiNoteExp;
import com.ss.android.ugc.aweme.hubble.api.ab.HubbleAiNoteSharePanelExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareActionService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0eDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084700eDx extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LIZLLL() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIIZ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.AI_NOTE.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        if (((Boolean) HubbleAiNoteExp.LIZ.getValue()).booleanValue() && !C1020003s3.LIZIZ((String) HubbleAiNoteSharePanelExp.LIZ.getValue())) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        int i;
        if (TiktokSkinHelper.isNightMode()) {
            i = R.drawable.__res_0x7f085384;
        } else {
            i = R.drawable.__res_0x7f085383;
        }
        return Integer.valueOf(i);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f117ffd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        String str;
        String string;
        String uid;
        Bundle extras;
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (awemeLIZ.getAwemeType() == 0) {
            str = "a1128.b98633.c63143";
        } else {
            str = "a1128.b98633.c161471";
        }
        SharePackage sharePackage = this.LIZ.LIZ;
        String str2 = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString(ExtraKey.enterFrom.getValue(), "");
        } else {
            string = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String aid = awemeLIZ.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        User author = awemeLIZ.getAuthor();
        if (author != null && (uid = author.getUid()) != null) {
            str2 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeLIZ.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("btm", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_to_ai_notebook_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.AINoteFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.AINoteFunction", "onFunctionShow", "()V", "0");
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String string;
        String str;
        String uid;
        C1080930e7s c1080930e7sLJJIIZ;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            Activity activity = null;
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
            Bundle extras = sharePackage.getExtras();
            String str2 = "";
            if (extras == null || (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) == null) {
                string = "";
            }
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ShareActionService shareActionService = (ShareActionService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ShareActionService.class));
            if (shareActionService != null && (c1080930e7sLJJIIZ = shareActionService.LJJIIZ(activity, this.LIZ.LIZ(), string)) != null) {
                c1080930e7sLJJIIZ.execute(context, sharePackage);
            }
            Aweme awemeLIZ = this.LIZ.LIZ();
            if (awemeLIZ.getAwemeType() == 0) {
                str = "a1128.b98633.c63143";
            } else {
                str = "a1128.b98633.c161471";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String aid = awemeLIZ.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("enter_from", string);
            User author = awemeLIZ.getAuthor();
            if (author != null && (uid = author.getUid()) != null) {
                str2 = uid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str2);
            eventMapBuilderNewBuilder.appendParam("aweme_type", awemeLIZ.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("btm", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_to_ai_notebook_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.AINoteFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.AINoteFunction", "handleClick", "()Z", "0");
            return true;
        }
        return false;
    }
}
