package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.DialogType;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eU2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1094670eU2 implements SheetAction {
    public final int a;
    public final AbstractC1082920eB5 b;
    public final String c;
    public final ShareCommandParams d;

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
        return R.drawable.__res_0x7f086cca;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "share_copy_token";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f118112;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f086cca;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118112);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20675815of.LIZIZ(this.b.LIZIZ(), "copy");
    }

    public C1094670eU2(int i, C20675315oa commonModel) {
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        this.a = i;
        this.b = commonModel;
        this.c = "CommandSharePlatformChannel";
        Lazy<Map<String, String>> lazy = CommandSharePlatformChannel.g;
        ShareCommandParams shareCommandParamsLIZ = C1094370eTY.LIZ(i);
        this.d = shareCommandParamsLIZ == null ? new ShareCommandParams() : shareCommandParamsLIZ;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(final Context context, final SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (context instanceof AppCompatActivity) {
            this.d.LIZJ(context, sharePackage, true);
            C1094660eU1 c1094660eU1 = new C1094660eU1();
            c1094660eU1.LJII = this.a;
            CommandMessage commandMessage = this.d.LJIIJ(sharePackage);
            Intrinsics.checkNotNullParameter(commandMessage, "commandMessage");
            c1094660eU1.LJIIIIZZ = commandMessage;
            c1094660eU1.LJIIIZ = "share_video";
            HashMap<String, String> extraKey = this.d.LJIILJJIL(sharePackage);
            Intrinsics.checkNotNullParameter(extraKey, "extraKey");
            c1094660eU1.LJ = extraKey;
            c1094660eU1.LJIIJ = this.d.LJIIIIZZ(sharePackage);
            c1094660eU1.LIZ(this.d.LJIIZILJ(sharePackage));
            c1094660eU1.LJIILJJIL = sharePackage.getIdentifier();
            c1094660eU1.LJIIL = sharePackage.getExtras().getString("enter_from");
            c1094660eU1.LJIIJJI = this.d.LJIILIIL(sharePackage, null);
            c1094660eU1.LIZIZ = true;
            c1094660eU1.LJFF = true;
            C1094720eU7 c1094720eU7 = new C1094720eU7(c1094660eU1);
            HashMap map = new HashMap();
            map.put("schema_type", Integer.valueOf(this.a));
            map.put("object_id", this.b.LIZIZ().getIdentifier());
            String string = this.b.LIZIZ().getExtras().getString("enter_from");
            if (string == null) {
                string = "";
            }
            map.put("enter_from", string);
            map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
            Object obj = this.b.LIZIZ().getExtras().get("panel_name");
            if (obj == null) {
                obj = "share_3row_panel";
            }
            map.put("panel_name", obj);
            C19914512pA.LIZ(map);
            c1094720eU7.LJIILIIL.putStringArrayList("command_dialog_bg", sharePackage.getExtras().getStringArrayList("command_dialog_bg"));
            c1094720eU7.LJIILIIL.putString("check_box_title", sharePackage.getExtras().getString("check_box_title"));
            ShareUtilImpl.LJJJLIIL().LJJIJIL(c1094720eU7, context, new C1094630eTy() { // from class: X.0eU4
                @Override // X.C1094630eTy
                public final void LIZJ(String desc) {
                    LiveSharePackage liveSharePackage;
                    String str;
                    ShareParams shareParams;
                    Intrinsics.checkNotNullParameter(desc, "desc");
                    C1094670eU2 c1094670eU2 = this.LIZ;
                    ShareCommandParams shareCommandParams = c1094670eU2.d;
                    int i = c1094670eU2.a;
                    String string2 = c1094670eU2.b.LIZIZ().getExtras().getString("enter_from");
                    if (string2 == null) {
                        string2 = "";
                    }
                    SharePackage sharePackage2 = sharePackage;
                    this.LIZ.b.LJ.get("listener");
                    shareCommandParams.LJIJ(i, string2, sharePackage2);
                    C1856210yIK c1856210yIK = LinkShareToThirdDialogFragment.Companion;
                    String identifier = this.LIZ.b.LIZIZ().getIdentifier();
                    C1094670eU2 c1094670eU22 = this.LIZ;
                    int i2 = c1094670eU22.a;
                    Pair[] pairArr = new Pair[2];
                    SharePackage sharePackageLIZIZ = c1094670eU22.b.LIZIZ();
                    if (sharePackageLIZIZ instanceof LiveSharePackage) {
                        liveSharePackage = (LiveSharePackage) sharePackageLIZIZ;
                    } else {
                        liveSharePackage = null;
                    }
                    if (liveSharePackage != null && (shareParams = liveSharePackage.a) != null && shareParams.isAnchor()) {
                        str = "anchor";
                    } else {
                        str = "audience";
                    }
                    pairArr[0] = TuplesKt.to("user_type", str);
                    pairArr[1] = TuplesKt.to("group_source", "live");
                    Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    int type = DialogType.DEFAULT.getType();
                    c1856210yIK.getClass();
                    LinkShareToThirdDialogFragment linkShareToThirdDialogFragmentLIZ = C1856210yIK.LIZ(desc, "", identifier, i2, false, type, null, mapMapOf);
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    linkShareToThirdDialogFragmentLIZ.showAllowingStateLoss(supportFragmentManager, "ShareToThirdDialogFragment");
                    String str2 = this.LIZ.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("shareCommand success, command:");
                    sb.append(desc);
                    CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb));
                }
            });
            C20675815of.LIZ(this.b.LIZIZ(), "copy");
        }
    }
}
