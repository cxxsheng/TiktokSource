package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ImStrangerDetailOptSetting;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722430uoY extends AbstractC1718440ui7 {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final int LJIIJ;

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.__res_0x7f082841;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f1142fe;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_selector_album_btn;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722430uoY(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1722430uoY.LJIILL(android.content.Context):void");
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(final Context context, Fragment fragment) {
        long jLJ;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = C1848800y6N.LIZ;
        String conversationId = this.LIZ.LIZ.getConversationId();
        boolean zIsGroupChat = this.LIZ.LIZ.isGroupChat();
        String entrance = this.LJ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        if (zIsGroupChat) {
            jLJ = -1;
        } else {
            jLJ = C1754620veT.LJ(conversationId);
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("entrance", entrance);
        if (zIsGroupChat) {
            str = "group";
        } else {
            str = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        if (jLJ > 0) {
            c1849320y7D.LJIJJLI(jLJ, "to_user_id");
        }
        C1866710yZG.LJFF("chat_album_click", c1849320y7D.builder());
        if (C1712660uYn.LIZ(this.LIZ, context)) {
            C1745020vOz.LJIIIIZZ(context, ImStrangerDetailOptSetting.LIZ(), 0, 12);
            return false;
        }
        Set<String> set = C1706630uP4.LIZ;
        if (C1706630uP4.LIZJ(context, this.LIZ.LIZ.getConversationId())) {
            return false;
        }
        C553460LgT.LIZLLL();
        C553460LgT.LIZJ();
        Task.callInBackground(new Callable() { // from class: X.0M7d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str3;
                PhotoPermissionChecker.newInstance().getClass();
                boolean zLIZLLL = PhotoPermissionChecker.LIZLLL();
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                if (zLIZLLL) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D2.LJJIFFI("has_permission", str3);
                C1866710yZG.LJFF("im_album_permission", c1849320y7D2.builder());
                return Unit.INSTANCE;
            }
        });
        PhotoPermissionChecker.newInstance().LIZIZ((Activity) context, "bpea-im_input_album_channel", new Callback() { // from class: X.0ueZ
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    C1722430uoY c1722430uoY = this.LIZ;
                    Context context2 = context;
                    c1722430uoY.getClass();
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getAvTools().LJIIZILJ()) {
                        c1722430uoY.LJIILL(context2);
                    } else {
                        platformAbility.getAvTools().LJIIIZ(true, context2, new ALambdaS507S0200000_34(c1722430uoY, context2, 39), AFLambdaS332S0000000_34.get$arr$(350));
                    }
                }
            }
        });
        return true;
    }
}
