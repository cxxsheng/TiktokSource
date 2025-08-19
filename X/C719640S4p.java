package X;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719640S4p implements InterfaceC765860TuH {
    public C0S1E LIZ;
    public final MutableLiveData<C715290Ruu> LIZIZ = new MutableLiveData<>();
    public final MutableLiveData<Bitmap> LIZJ = new MutableLiveData<>();
    public final MutableLiveData<Boolean> LIZLLL = new MutableLiveData<>();
    public LifecycleOwner LJ;

    @Override // X.InterfaceC765860TuH
    public final void LJ(Context context, LifecycleOwner owner, VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
    }

    @Override // X.InterfaceC765860TuH
    public final MutableLiveData<Boolean> LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC765860TuH
    public final MutableLiveData<Bitmap> LJIIIIZZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC765860TuH
    public final C0S1E LIZ() {
        return LJIIIZ();
    }

    @Override // X.InterfaceC765860TuH
    public final boolean LJFF() {
        return SettingsManager.getInstance().getBooleanValue("is_low_memory_machine_for_tools", false);
    }

    @Override // X.InterfaceC765860TuH
    public final void LJII() {
        this.LIZIZ.setValue(C715290Ruu.LIZJ());
    }

    public final C0S1E LJIIIZ() {
        C0S1E c0s1e = this.LIZ;
        if (c0s1e != null) {
            return c0s1e;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    @Override // X.InterfaceC765860TuH
    public final void LIZLLL(float f) {
        this.LIZIZ.setValue(C715290Ruu.LIZLLL((long) (LJIIIZ().LJIJJ.getDuration() * f)));
    }

    @Override // X.InterfaceC765860TuH
    public final C02XT LJI(int i) {
        C0S1H c0s1h = LJIIIZ().LJIJJ;
        LifecycleOwner lifecycleOwner = this.LJ;
        VEEditor.GET_FRAMES_FLAGS get_frames_flags = null;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            lifecycleOwner = null;
        }
        if (C720370S7k.LIZ()) {
            get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
        }
        return new C0S4B(c0s1h, lifecycleOwner, i, get_frames_flags, "choose_cover");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x017e  */
    @Override // X.InterfaceC765860TuH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.AbstractActivityC765790TuA r18, X.AbstractActivityC765790TuA r19, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r20, int r21) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C719640S4p.LIZIZ(X.0TuA, X.0TuA, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, int):void");
    }
}
