package X;

import Y.ACListenerS532S0100000_3;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.dialog.ReplayDialog;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.071b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18364071b extends C071P {
    public final C071I LIZIZ;

    public C18364071b(C071I session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZIZ = session;
    }

    @Override // X.C071P
    public final void LIZIZ(Map<String, ? extends Object> extra) {
        RoomError roomError;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Object obj = extra.get("key_error");
        ReplayDialog replayDialog = null;
        if ((obj instanceof RoomError) && (roomError = (RoomError) obj) != null) {
            ReplayDialog replayDialog2 = this.LIZIZ.LJJII;
            if (replayDialog2 != null && replayDialog2.isShowing()) {
                replayDialog2.dismiss();
            }
            if (roomError.getErrorCode() == 30006) {
                C1721806hx.LIZ(this.LIZIZ.LIZLLL).LIZLLL("blacklist_request_enter", null, new Object[0]);
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) roomError.LIZJ, (CharSequence) "30005", false, 2, (Object) null) && roomError.getErrorCode() != 30005) {
                String string = this.LIZIZ.LIZ.getString(R.string.__res_0x7f11adb3);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = roomError.LIZLLL;
                if ((true ^ StringsKt__StringsKt.isBlank(str)) && str != null) {
                    string = str;
                }
                C071X c071xLIZ = LIZ();
                roomError.LIZ(string);
                roomError.LJ = EndReason.ENTER_FAILED.INSTANCE;
                c071xLIZ.LIZ(C071V.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError)));
                return;
            }
            ReplayDialog replayDialog3 = this.LIZIZ.LJJII;
            if (replayDialog3 != null && replayDialog3.isShowing()) {
                return;
            }
            this.LIZIZ.LJIIIZ.LJIL.setValue("show");
            C071I c071i = this.LIZIZ;
            C18445074e c18445074e = new C18445074e(c071i.LIZ, 0);
            c18445074e.LIZ.LJFF = false;
            c18445074e.LIZIZ(R.string.__res_0x7f11adc3);
            c18445074e.LIZ(0, R.string.__res_0x7f11adc2, new ACListenerS532S0100000_3(this, 27));
            c18445074e.LIZ(1, R.string.__res_0x7f11b10f, new ACListenerS532S0100000_3(this, 28));
            Context context = c18445074e.LIZ.LIZIZ;
            if (context != null) {
                new ReplayDialog(context, c18445074e.LIZ);
            }
            Context context2 = c18445074e.LIZ.LIZIZ;
            if (context2 != null) {
                replayDialog = new ReplayDialog(context2, c18445074e.LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(replayDialog);
            }
            c071i.LJJII = replayDialog;
        }
    }
}
