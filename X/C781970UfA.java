package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.config.AbstractDualCameraConfigAcquirer;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.utils.UrlDescription;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0UfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781970UfA implements InterfaceC782000UfD {
    public static final C781970UfA LIZ = new C781970UfA();
    public static FragmentActivity LIZIZ;

    public static C781960Uf9 LIZJ() {
        FragmentActivity fragmentActivity = LIZIZ;
        if (fragmentActivity != null) {
            return (C781960Uf9) ViewModelProviders.of(fragmentActivity).get(C781960Uf9.class);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC782000UfD
    public final InterfaceC781990UfC LIZ(String str) {
        MutableLiveData mutableLiveData;
        AbstractDualCameraConfigAcquirer abstractDualCameraConfigAcquirer;
        C781960Uf9 c781960Uf9LIZJ = LIZJ();
        if (c781960Uf9LIZJ != null && (mutableLiveData = c781960Uf9LIZJ.b) != null && (abstractDualCameraConfigAcquirer = (AbstractDualCameraConfigAcquirer) mutableLiveData.getValue()) != null) {
            return (InterfaceC781990UfC) abstractDualCameraConfigAcquirer.LIZIZ(new C0UTF(AbstractDualCameraConfigAcquirer.DualCameraConfigType.DualCameraParamConfig, str));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC782000UfD
    public final String LIZIZ(String str, boolean z) {
        Map<UrlDescription, String> map;
        UrlDescription urlDescription;
        MutableLiveData mutableLiveData;
        C781950Uf8 c781950Uf8;
        Map<String, Pair<Boolean, Boolean>> map2;
        Pair<Boolean, Boolean> pair;
        UrlDescription urlDescription2;
        MutableLiveData mutableLiveData2;
        C781950Uf8 c781950Uf82;
        Map<String, Map<UrlDescription, String>> map3;
        if (str == null) {
            return null;
        }
        C781960Uf9 c781960Uf9LIZJ = LIZJ();
        if (c781960Uf9LIZJ != null && (mutableLiveData2 = c781960Uf9LIZJ.a) != null && (c781950Uf82 = (C781950Uf8) mutableLiveData2.getValue()) != null && (map3 = c781950Uf82.LIZJ) != null) {
            map = map3.get(str);
        } else {
            map = null;
        }
        C781960Uf9 c781960Uf9LIZJ2 = LIZJ();
        if (c781960Uf9LIZJ2 != null && (mutableLiveData = c781960Uf9LIZJ2.a) != null && (c781950Uf8 = (C781950Uf8) mutableLiveData.getValue()) != null && (map2 = c781950Uf8.LIZIZ) != null && (pair = map2.get(str)) != null && !pair.getSecond().booleanValue()) {
            if (z) {
                if (map == null) {
                    return null;
                }
                urlDescription2 = UrlDescription.Front;
            } else {
                if (map == null) {
                    return null;
                }
                urlDescription2 = UrlDescription.FrontThumbnail;
            }
            return map.get(urlDescription2);
        }
        if (z) {
            if (map == null) {
                return null;
            }
            urlDescription = UrlDescription.Back;
        } else {
            if (map == null) {
                return null;
            }
            urlDescription = UrlDescription.BackThumbnail;
        }
        return map.get(urlDescription);
    }
}
