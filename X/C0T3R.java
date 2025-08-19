package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.gamora.editor.prompt.EditPromptConfigHelper;
import java.util.Map;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3R, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T3R implements InterfaceC729590Scs {
    public final FragmentActivity LIZ;
    public final Map<Integer, View> LIZIZ;
    public final VideoPublishEditModel LIZJ;
    public InterfaceC1386040m3z LIZLLL;

    @Override // X.InterfaceC729590Scs
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC729590Scs
    public final EditPromptConfigHelper.EditPromptConfig getConfig() {
        return EditPromptConfigHelper.EditPromptConfig.RED_PACKET;
    }

    @Override // X.InterfaceC729590Scs
    public final boolean shouldShow() {
        return VideoPublishEditModelExt.LJJLIIIJJIZ(this.LIZJ);
    }

    @Override // X.InterfaceC729590Scs
    public final void hide() {
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZLLL;
        if (interfaceC1386040m3z != null) {
            InterfaceC1386040m3z interfaceC1386040m3z2 = null;
            if (interfaceC1386040m3z.isShowing()) {
                InterfaceC1386040m3z interfaceC1386040m3z3 = this.LIZLLL;
                if (interfaceC1386040m3z3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
                } else {
                    interfaceC1386040m3z2 = interfaceC1386040m3z3;
                }
                interfaceC1386040m3z2.dismiss();
            }
        }
    }

    @Override // X.InterfaceC729590Scs
    public final void LIZ(View view, Function0<Unit> onShow) {
        int i;
        View view2;
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Map<Integer, View> map = this.LIZIZ;
        if (map != null && (view2 = map.get(Integer.valueOf(EditPromptConfigHelper.EditPromptConfig.RED_PACKET.getAnchor()))) != null) {
            view = view2;
        } else if (view == null) {
            return;
        }
        String editPrompt = RedPacketSettings.LIZ().getEditPrompt();
        if (editPrompt == null) {
            editPrompt = C739390Ssg.LIZJ(R.string.__res_0x7f118d6e);
        }
        FragmentActivity fragmentActivity = this.LIZ;
        C1386130m48 c1386130m48 = new C1386130m48();
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LJIIL = editPrompt;
        c1386110m46.LIZIZ = 5000L;
        c1386110m46.LJ = true;
        this.LIZLLL = CreativeStylePopoverFactory.LIZ(fragmentActivity, 1016, c1386130m48);
        Intrinsics.checkNotNullParameter(this.LIZJ, "<this>");
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZLLL;
        if (interfaceC1386040m3z == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
            interfaceC1386040m3z = null;
        }
        if (C0RKJ.LIZ(this.LIZ)) {
            i = 5;
        } else {
            i = 3;
        }
        interfaceC1386040m3z.LJIILIIL(view, i, true);
        try {
            VideoEditPageMobHelper.LJJLIIIJILLIZJL(this.LIZJ, "red_packet");
        } catch (UninitializedPropertyAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.pro245.edi51", "s", "kotlin/UninitializedPropertyAccessException", ProfileManager.VERSION);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Publish Edit Model late init exception:");
            sb.append(e.getMessage());
            C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
        }
        onShow.invoke();
    }

    public C0T3R(FragmentActivity activity, Map<Integer, View> map, VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.LIZ = activity;
        this.LIZIZ = map;
        this.LIZJ = editModel;
    }
}
