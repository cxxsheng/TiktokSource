package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.EditAudioEffectScene;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SJV implements C0SKA {
    public final /* synthetic */ EditAudioEffectScene LIZ;

    @Override // X.C0SKA
    public final void onFail(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public C0SJV(EditAudioEffectScene editAudioEffectScene) {
        this.LIZ = editAudioEffectScene;
    }

    @Override // X.C0SKA
    public final void onSuccess(List<? extends Effect> favoriteList) {
        PagerAdapter adapter;
        C0SJZ c0sjzLJJ;
        Intrinsics.checkNotNullParameter(favoriteList, "favoriteList");
        EditAudioEffectScene editAudioEffectScene = this.LIZ;
        editAudioEffectScene.n = favoriteList;
        editAudioEffectScene.LLJJJIL(editAudioEffectScene.f12413m);
        ViewPager viewPager = this.LIZ.e;
        String uploadId = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        C723420SJd c723420SJd = (C723420SJd) adapter;
        EditAudioEffectScene editAudioEffectScene2 = this.LIZ;
        if (c723420SJd != null && (c0sjzLJJ = c723420SJd.LJJ()) != null) {
            c0sjzLJJ.LIZIZ(editAudioEffectScene2.n);
        }
        AudioEffectParam audioEffectParam = this.LIZ.LLJJL().veAudioEffectParam;
        if (audioEffectParam != null) {
            uploadId = audioEffectParam.getUploadId();
        }
        if (StringExtKt.isNotNullOrEmpty(uploadId)) {
            this.LIZ.LLJLLL(uploadId);
        }
    }
}
