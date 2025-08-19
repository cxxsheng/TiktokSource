package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentAudioPlayerNewApiSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1053660dPt implements InterfaceC1061360dcJ, InterfaceC1051350dMA {
    public final InterfaceC1048240dH9 a;
    public final FragmentActivity b;
    public InterfaceC1052840dOZ c;
    public CommentRoot<?> d;
    public Fragment e;
    public boolean f;
    public CommentColorMode g;

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA SE() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 params, String eventName) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public InterfaceC1051350dMA referrerTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1061360dcJ
    public CommentRoot<?> LJIIJJI() {
        return this.d;
    }

    @Override // X.InterfaceC1061360dcJ
    public Context getContext() {
        return this.b;
    }

    public final void LIZ(InterfaceC1052840dOZ interfaceC1052840dOZ) {
        if (((Boolean) CommentAudioPlayerNewApiSettings.LIZ.getValue()).booleanValue()) {
            if (!(interfaceC1052840dOZ instanceof C1053670dPu)) {
                interfaceC1052840dOZ = new C1053670dPu(interfaceC1052840dOZ);
            }
            this.c = interfaceC1052840dOZ;
        }
    }

    public AbstractC1053660dPt(InterfaceC1048240dH9 mPageOwner, FragmentActivity mActivity) {
        Intrinsics.checkNotNullParameter(mPageOwner, "mPageOwner");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.a = mPageOwner;
        this.b = mActivity;
        this.g = CommentColorMode.MODE_LIGHT;
    }
}
