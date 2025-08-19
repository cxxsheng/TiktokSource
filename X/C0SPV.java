package X;

import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SPV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SPV extends C0SIV {
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final List<String> LJFF;

    public final NLEEditorContext LIZLLL() {
        return (NLEEditorContext) this.LIZLLL.getValue();
    }

    @Override // X.C0SIY
    public final boolean LIZ(C724500SNh funcItem) {
        Intrinsics.checkNotNullParameter(funcItem, "funcItem");
        return this.LJFF.contains(funcItem.LIZLLL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SPV(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 32));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 33));
        this.LJFF = CollectionsKt__CollectionsKt.mutableListOf("text_add", "auto_subtitle", "add_sticker", "subtitle_edit", "subtitle_style", "subtitle_delete", "text_edit", "text_audio", "text_style", "text_copy", "text_delete", "text_apply_current", "text_apply_all", "sticker_replace", "sticker_copy", "sticker_mirror", "sticker_delete", "sticker_apply_current", "sticker_apply_all");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // X.C0SIY
    public final void LIZIZ(C724500SNh funcItem) {
        Intrinsics.checkNotNullParameter(funcItem, "funcItem");
        if (!funcItem.LJFF) {
            String string = this.LIZ.getString(R.string.__res_0x7f110378);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C0SU7.LIZJ(string);
        }
        String str = funcItem.LIZLLL;
        switch (str.hashCode()) {
            case -2117013948:
                if (str.equals("text_audio")) {
                    C722920SHf.LJIJI(LIZLLL(), "text_audio_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -2100400097:
                if (str.equals("text_style")) {
                    C722920SHf.LJIJI(LIZLLL(), "text_style_event", Long.valueOf(SystemClock.elapsedRealtime()));
                    break;
                }
                break;
            case -2085359359:
                if (str.equals("sticker_mirror")) {
                    C722920SHf.LJIJI(LIZLLL(), "sticker_mirror_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -2031510217:
                if (str.equals("sticker_copy")) {
                    C722920SHf.LJIJI(LIZLLL(), "sticker_copy_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -1648141622:
                if (str.equals("subtitle_style")) {
                    C722920SHf.LJIJI(LIZLLL(), "auto_subtitle_style_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -1331351362:
                if (str.equals("text_apply_all")) {
                    C722920SHf.LJIJI(LIZLLL(), "text_apply_all_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -1131577091:
                if (str.equals("text_delete")) {
                    C722920SHf.LJIJI(LIZLLL(), "text_delete_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -1038067897:
                if (str.equals("text_copy")) {
                    C722920SHf.LJIJI(LIZLLL(), "text_copy_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -1038019108:
                if (str.equals("text_edit")) {
                    C722920SHf.LJIJI(LIZLLL(), "text_edit_event", Long.valueOf(SystemClock.elapsedRealtime()));
                    break;
                }
                break;
            case -1003319665:
                if (str.equals("text_add")) {
                    C722920SHf.LJIJI(LIZLLL(), "add_text_click_event", Long.valueOf(SystemClock.elapsedRealtime()));
                    break;
                }
                break;
            case -773614424:
                if (str.equals("auto_subtitle")) {
                    C722920SHf.LJIJI(LIZLLL(), "auto_subtitle_click_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -647356210:
                if (str.equals("sticker_apply_all")) {
                    C722920SHf.LJIJI(LIZLLL(), "sticker_apply_all_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -570951777:
                if (str.equals("add_sticker")) {
                    C722920SHf.LJIJI(LIZLLL(), "add_sticker_click_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -195635790:
                if (str.equals("sticker_replace")) {
                    C722920SHf.LJIJI(LIZLLL(), "sticker_replace_event", Unit.INSTANCE);
                    break;
                }
                break;
            case -21717482:
                if (str.equals("text_apply_current")) {
                    C722920SHf.LJIJI(LIZLLL(), "text_apply_current_event", Unit.INSTANCE);
                    break;
                }
                break;
            case 3533746:
                if (str.equals("subtitle_delete")) {
                    C722920SHf.LJIJI(LIZLLL(), "auto_subtitle_delete_event", Unit.INSTANCE);
                    break;
                }
                break;
            case 1054779857:
                if (str.equals("subtitle_edit")) {
                    C722920SHf.LJIJI(LIZLLL(), "auto_subtitle_edit_event", Unit.INSTANCE);
                    break;
                }
                break;
            case 1549993510:
                if (str.equals("sticker_apply_current")) {
                    C722920SHf.LJIJI(LIZLLL(), "sticker_apply_current_event", Unit.INSTANCE);
                    break;
                }
                break;
            case 1948060397:
                if (str.equals("sticker_delete")) {
                    C722920SHf.LJIJI(LIZLLL(), "sticker_delete_event", Unit.INSTANCE);
                    break;
                }
                break;
        }
    }
}
