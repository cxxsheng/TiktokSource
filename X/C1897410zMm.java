package X;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse.ChapterBrowseScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse.IChapterBrowseTitleBarView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse.IChapterListScrollView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897410zMm extends LogicComponent<InterfaceC548100LUv> implements InterfaceC680210QfQ, InterfaceC548100LUv {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final ChapterBrowseScene c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC548100LUv
    public final void BZ0() {
        this.c.LLJJIJIIJIL();
    }

    @Override // X.InterfaceC548100LUv
    public final void GO() {
        IChapterBrowseTitleBarView iChapterBrowseTitleBarView = this.c.e;
        if (iChapterBrowseTitleBarView != null) {
            iChapterBrowseTitleBarView.setTitleTagVisible(false);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.b3p, this.c, "bottomSceneTag");
        this.a.hide(this.c);
    }

    @Override // X.InterfaceC548100LUv
    public final void YX0() throws Resources.NotFoundException {
        final ChapterBrowseScene chapterBrowseScene = this.c;
        if (!chapterBrowseScene.b.isAdded(chapterBrowseScene)) {
            chapterBrowseScene.b.add(R.id.b3p, chapterBrowseScene, "bottomSceneTag", R.anim.bottom_in);
        } else {
            chapterBrowseScene.b.show(chapterBrowseScene, R.anim.bottom_in);
        }
        if (SmartChapterExperiment.LIZ()) {
            if (Intrinsics.areEqual(((VideoChapterManager) chapterBrowseScene.i.getValue(chapterBrowseScene, ChapterBrowseScene.q[3])).o, ProfileManager.VERSION)) {
                IChapterBrowseTitleBarView iChapterBrowseTitleBarView = chapterBrowseScene.e;
                if (iChapterBrowseTitleBarView != null) {
                    iChapterBrowseTitleBarView.setTitleTagVisible(true);
                }
            } else {
                IChapterBrowseTitleBarView iChapterBrowseTitleBarView2 = chapterBrowseScene.e;
                if (iChapterBrowseTitleBarView2 != null) {
                    iChapterBrowseTitleBarView2.setTitleTagVisible(false);
                }
            }
            SceneExtensionsKt.LIZJ(chapterBrowseScene, new Runnable() { // from class: X.0zMn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float fApplyDimension;
                    ViewGroup viewGroup = chapterBrowseScene.n;
                    if (viewGroup != null) {
                        fApplyDimension = viewGroup.getHeight();
                    } else {
                        fApplyDimension = TypedValue.applyDimension(1, 56.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    }
                    ChapterBrowseScene chapterBrowseScene2 = chapterBrowseScene;
                    ((InterfaceC1897470zMs) chapterBrowseScene2.g.getValue(chapterBrowseScene2, ChapterBrowseScene.q[1])).mn(-fApplyDimension);
                }
            });
        }
    }

    @Override // X.InterfaceC548100LUv
    public final void Dx0(int i) {
        IChapterListScrollView iChapterListScrollView = this.c.c;
        if (iChapterListScrollView != null) {
            iChapterListScrollView.setSelectChapter(0);
        }
    }

    @Override // X.InterfaceC548100LUv
    public final void aF0(String titleStr) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        ChapterBrowseScene chapterBrowseScene = this.c;
        chapterBrowseScene.getClass();
        IChapterBrowseTitleBarView iChapterBrowseTitleBarView = chapterBrowseScene.e;
        if (iChapterBrowseTitleBarView != null) {
            iChapterBrowseTitleBarView.setTitle(titleStr);
        }
    }

    public C1897410zMm(C1897930zNc parentScene, ObjectContainer diContainer) {
        ChapterBrowseScene chapterBrowseScene = new ChapterBrowseScene(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = chapterBrowseScene;
    }
}
