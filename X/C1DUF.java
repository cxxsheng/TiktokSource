package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.SoundEffectListFragment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DUF, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DUF extends FragmentStatePagerAdapter {
    public final C725230SQc[] a;
    public final ObjectContainer b;
    public C1DUY c;
    public int d;
    public final HashMap<Integer, SoundEffectListFragment> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.length;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(final int i) {
        C1DUW c1duw;
        if (this.e.get(Integer.valueOf(i)) == null) {
            HashMap<Integer, SoundEffectListFragment> map = this.e;
            Integer numValueOf = Integer.valueOf(i);
            SoundEffectListFragment soundEffectListFragment = new SoundEffectListFragment();
            C1DUY c1duy = this.c;
            if (c1duy != null) {
                c1duw = new C1DUW(new C1DUY() { // from class: X.1DUE
                    @Override // X.C1DUY
                    public final void LIZ(MusicBuzModel musicBuzModel) {
                        SoundEffectListFragment soundEffectListFragment2;
                        C1DUS c1dus;
                        Intrinsics.checkNotNullParameter(musicBuzModel, "musicBuzModel");
                        C1DUF c1duf = this.LIZ;
                        int i2 = c1duf.d;
                        if (i2 != i) {
                            if (i2 != -1 && (soundEffectListFragment2 = c1duf.e.get(Integer.valueOf(i2))) != null && (c1dus = soundEffectListFragment2.h) != null) {
                                c1dus.LLLLLL();
                            }
                            this.LIZ.d = i;
                        }
                    }
                }, c1duy);
            } else {
                c1duw = null;
            }
            C725230SQc config = this.a[i];
            Object objLJII = this.b.LJII(null, C1DUQ.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
            C1DUQ dataApi = (C1DUQ) objLJII;
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(dataApi, "dataApi");
            soundEffectListFragment.d = config;
            soundEffectListFragment.e = dataApi;
            soundEffectListFragment.c = c1duw;
            map.put(numValueOf, soundEffectListFragment);
        }
        SoundEffectListFragment soundEffectListFragment2 = this.e.get(Integer.valueOf(i));
        Intrinsics.checkNotNull(soundEffectListFragment2);
        return soundEffectListFragment2;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.destroyItem(container, i, object);
        this.e.put(Integer.valueOf(i), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DUF(FragmentManager fm, C725230SQc[] categoryList, ObjectContainer diContainer) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(categoryList, "categoryList");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = categoryList;
        this.b = diContainer;
        this.d = -1;
        this.e = new HashMap<>();
    }
}
