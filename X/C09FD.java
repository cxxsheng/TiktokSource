package X;

import android.graphics.Color;
import android.util.LruCache;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.ab.FeedColouringExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09FD, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09FD extends C532180KnF {
    public final ImageView c;
    public final FeedItemFragmentVM d;

    public abstract void LIZJ(Aweme aweme);

    public abstract void LIZLLL(Aweme aweme);

    @Override // X.C532180KnF, X.InterfaceC532190KnG
    public final void LIZ(Aweme aweme) {
        if (FeedColouringExperiment.LIZ().getHorizontalColouringType() == 1) {
            LIZJ(aweme);
        } else {
            LIZLLL(aweme);
        }
    }

    public C09FD(ImageView colouringContainer, FeedItemFragmentVM feedItemFragmentVM) {
        Intrinsics.checkNotNullParameter(colouringContainer, "colouringContainer");
        this.c = colouringContainer;
        this.d = feedItemFragmentVM;
    }

    public final void LJ(int i, Aweme aweme) {
        MutableLiveData<Integer> mutableLiveData;
        int horizontalColorTransparency = (i & ViewCompat.MEASURED_SIZE_MASK) | (FeedColouringExperiment.LIZ().getHorizontalColorTransparency() << 24);
        this.c.setBackgroundColor(horizontalColorTransparency);
        LruCache<String, Integer> lruCache = C09FE.LIZ;
        if (aweme != null) {
            int iAlpha = Color.alpha(horizontalColorTransparency);
            float f = 255;
            C09FE.LIZIZ.put(aweme.getAid(), Integer.valueOf(Color.argb(255, (int) (((Color.red(horizontalColorTransparency) * iAlpha) * 1.0f) / f), (int) (((Color.green(horizontalColorTransparency) * iAlpha) * 1.0f) / f), (int) (((Color.blue(horizontalColorTransparency) * iAlpha) * 1.0f) / f))));
            C09FE.LIZ.put(aweme.getAid(), Integer.valueOf(horizontalColorTransparency));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.d;
        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.T6) != null) {
            mutableLiveData.setValue(Integer.valueOf(horizontalColorTransparency));
        }
    }
}
