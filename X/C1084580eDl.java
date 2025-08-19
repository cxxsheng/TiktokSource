package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084580eDl implements SheetAction {
    public final Function0<Unit> a;
    public final Function0<Unit> b;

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
        return R.drawable.__res_0x7f0830a2;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f118125;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0830a2;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.share_to_daily.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        String strLJJIII = C2253641D2p.LIZIZ.LJJIII();
        if (strLJJIII == null) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118125);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            return strLJJIII2;
        }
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
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public C1084580eDl(Function0<Unit> executor, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.a = executor;
        this.b = function0;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ALog.i("ShareToDailyActionMusicDelegate", "doForward2StoryWithLoginCheck exp group");
        C2018307og.LIZ(context, new ALambdaS497S0200000_24(context, this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }
}
