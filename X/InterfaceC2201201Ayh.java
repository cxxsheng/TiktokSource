package X;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.collection.WeakHandler;
import java.util.List;

/* renamed from: X.1Ayh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2201201Ayh extends WeakHandler.IHandler {
    void bindView(InterfaceC539680KzL interfaceC539680KzL);

    void chooseImage(int i);

    void chooseImageAfterPermissionReady(int i);

    void dismissProgressDialog();

    void enableGalleryActivityAnimation(boolean z);

    InterfaceC539640KzH getHeadUploadHelper();

    void initHeadUploadHelper(Activity activity, Fragment fragment);

    boolean onActivityResult(int i, int i2, Intent intent);

    void onClickAvatarImage(C539650KzI c539650KzI);

    void onClickUploadAvatarImage(int i);

    void uploadAvatar();

    void uploadAvatar(String str, List<C2376871HuM> list);
}
