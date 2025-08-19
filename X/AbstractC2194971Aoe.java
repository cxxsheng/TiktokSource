package X;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;

/* renamed from: X.1Aoe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2194971Aoe extends C1363370lTQ {
    public final MutableLiveData<Boolean> c;
    public MusicCardExtensionDialogContext d;
    public final MutableLiveData e;
    public final MutableLiveData<Integer> f;
    public final MutableLiveData g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData i;
    public Boolean j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Drawable> f4594m;
    public final MutableLiveData n;

    public abstract boolean Yk1();

    public void loadMore() {
    }

    public abstract void refresh();

    public AbstractC2194971Aoe() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.e = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.h = mutableLiveData3;
        this.i = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.k = mutableLiveData4;
        this.l = mutableLiveData4;
        MutableLiveData<Drawable> mutableLiveData5 = new MutableLiveData<>();
        this.f4594m = mutableLiveData5;
        this.n = mutableLiveData5;
    }
}
