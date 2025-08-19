package X;

import Y.AComparatorS70S0000000_17;
import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.prompt.EditPromptShowHelper$maybeRemoveOldPrompt$1;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0SEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722230SEo {
    public final FragmentActivity LIZ;
    public final Map<Integer, View> LIZIZ;
    public final EditToolbarViewModel LIZJ;
    public final ArrayList<InterfaceC729590Scs> LIZLLL;

    public C722230SEo(FragmentActivity activity, Map<Integer, View> toolbarViewMap, VideoPublishEditModel editModel, EditToolbarViewModel toolbarViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(toolbarViewMap, "toolbarViewMap");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(toolbarViewModel, "toolbarViewModel");
        this.LIZ = activity;
        this.LIZIZ = toolbarViewMap;
        this.LIZJ = toolbarViewModel;
        ArrayList<InterfaceC729590Scs> arrayList = new ArrayList<>();
        this.LIZLLL = arrayList;
        arrayList.add(new C0T3R(activity, toolbarViewMap, editModel));
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS70S0000000_17(32));
        }
        HashSet hashSet = new HashSet();
        if (C729620Scv.LIZLLL.getBoolean("ai_music_guide_show", false) || C729620Scv.LIZJ.getBoolean("show_combine_shoot_mode_tip", false)) {
            hashSet.add("music");
            hashSet.add("effect");
            hashSet.add("sticker");
            hashSet.add("voice");
            hashSet.add("status_background");
            hashSet.add("text");
        }
        if (!hashSet.isEmpty()) {
            if (!hashSet.isEmpty()) {
                Iterator<InterfaceC729590Scs> it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC729590Scs next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (hashSet.contains(next.getConfig().getTag())) {
                        it.remove();
                    }
                }
            }
            C729620Scv.LIZ.LJ(hashSet);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EditPromptShowHelper$maybeRemoveOldPrompt$1(null), 2, null);
        }
        ((LiveData) this.LIZJ.H.getValue()).observe(this.LIZ, new AObjectS155S0100000_17(this, 116));
        ((LiveData) this.LIZJ.G.getValue()).observe(this.LIZ, new AObjectS155S0100000_17(this, 117));
    }
}
