package X;

import androidx.activity.result.ActivityResultCaller;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditActionsPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditBasePresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditInputPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditKeyboardPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditTitlePresenter;
import com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0WxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844140WxF extends ClassroomBaseFragment implements InterfaceC844070Wx8 {
    public final int g = R.layout.__res_0x7f0d0689;

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/note/edit/NoteEditFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NoteEditFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment
    public final List<QUIModule> subModules() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment
    public final int getLayoutId() {
        return this.g;
    }

    @Override // X.InterfaceC844070Wx8
    public final InterfaceC844030Wx4 getVideoController() {
        InterfaceC844070Wx8 interfaceC844070Wx8;
        ActivityResultCaller parentFragment = getParentFragment();
        if (!(parentFragment instanceof InterfaceC844070Wx8) || (interfaceC844070Wx8 = (InterfaceC844070Wx8) parentFragment) == null) {
            return null;
        }
        return interfaceC844070Wx8.getVideoController();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C844120WxD.LJFF(NotePageType.NoteEditPage, ((C843710WwY) this.c.getValue()).Zk1());
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment
    public final List<QIPresenter> subPresenters() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new NoteEditBasePresenter[]{new NoteEditTitlePresenter(), new NoteEditCommitPresenter(), new NoteEditInputPresenter(), new NoteEditKeyboardPresenter(), new NoteEditImageListPresenter(), new NoteEditActionsPresenter()});
    }
}
