package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.command.VideoShareCommandParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.utils.ShareCommandManager;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1094640eTz implements SheetAction {
    public final Aweme a;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f0830ab;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f11804f;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0830ab;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.copyToken.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public C1094640eTz(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(final Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Lazy<Map<String, String>> lazy = CommandSharePlatformChannel.g;
        ShareCommandParams shareCommandParamsLIZ = C1094370eTY.LIZ(CommandServiceImpl.LIZJ().LIZIZ(this.a));
        if (shareCommandParamsLIZ == null) {
            shareCommandParamsLIZ = VideoShareCommandParams.INSTANCE;
        }
        C1094660eU1 c1094660eU1 = new C1094660eU1();
        CommandMessage commandMessage = shareCommandParamsLIZ.LJIIJ(sharePackage);
        Intrinsics.checkNotNullParameter(commandMessage, "commandMessage");
        c1094660eU1.LJIIIIZZ = commandMessage;
        c1094660eU1.LJII = CommandServiceImpl.LIZJ().LIZIZ(this.a);
        c1094660eU1.LJIIIZ = "copy_code";
        c1094660eU1.LJFF = true;
        Object obj = "";
        c1094660eU1.LJIIJJI = shareCommandParamsLIZ.LJIILIIL(sharePackage, "");
        c1094660eU1.LJIILJJIL = sharePackage.getIdentifier();
        c1094660eU1.LJIIL = sharePackage.getExtras().getString("enter_from");
        C1094720eU7 c1094720eU7 = new C1094720eU7(c1094660eU1);
        HashMap map = new HashMap();
        map.put("schema_type", Integer.valueOf(CommandServiceImpl.LIZJ().LIZIZ(this.a)));
        String string = sharePackage.getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        map.put("enter_from", string);
        map.put("object_id", sharePackage.getIdentifier());
        map.put("click_area", key());
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        Object obj2 = sharePackage.getExtras().get("panel_name");
        if (obj2 != null) {
            obj = obj2;
        }
        map.put("panel_name", obj);
        C19914512pA.LIZ(map);
        C1093370eRw.LIZIZ(map);
        ShareCommandManager.LIZLLL(c1094720eU7, context, new C1094630eTy() { // from class: X.0eU0
            @Override // X.C1094630eTy
            public final void LIZJ(String desc) {
                Intrinsics.checkNotNullParameter(desc, "desc");
                DuxToast.showText(context, "内容已复制");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("复制口令成功 ");
                sb.append(desc);
                CrashlyticsWrapper.log("CopyTokenAction", StringBuilderCache.release(sb));
            }
        });
    }
}
