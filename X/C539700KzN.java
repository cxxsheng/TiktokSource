package X;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539700KzN extends Fragment implements C0L02, SceneInterface {
    public Function1<? super String, Unit> c;
    public InterfaceC539640KzH d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/avatar/AvatarChooseStubFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AvatarChooseStubFragment";
    }

    @Override // X.C0L02
    public final void onUploadAvatar() {
    }

    @Override // X.C0L02
    public final void onChooseAvatar(String str) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Function1<? super String, Unit> function1 = this.c;
        if (function1 != null) {
            if (str == null) {
                str = "";
            }
            function1.invoke(str);
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        FragmentActivity activity = getActivity();
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.0KzO
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "AvatarChooseStubFragment_onCreate");
        InterfaceC539640KzH interfaceC539640KzHCreateHeadUploadHelper = c19512111Fk.createHeadUploadHelper(activity, this, weakHandler, this);
        this.d = interfaceC539640KzHCreateHeadUploadHelper;
        if (interfaceC539640KzHCreateHeadUploadHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iHeadUploadHelper");
            interfaceC539640KzHCreateHeadUploadHelper = null;
        }
        interfaceC539640KzHCreateHeadUploadHelper.onClickUploadAvatarImage(0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        InterfaceC539640KzH interfaceC539640KzH = this.d;
        if (interfaceC539640KzH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iHeadUploadHelper");
            interfaceC539640KzH = null;
        }
        interfaceC539640KzH.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
