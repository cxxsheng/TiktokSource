package X;

import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0mHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class ActivityC1394580mHl extends AppCompatActivity {
    static {
        new Object() { // from class: X.0mHm
        };
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            ClassLoader classLoader2 = super.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader2, "getClassLoader(...)");
            return classLoader2;
        }
        return classLoader;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    @Subscribe
    public final void onUserGenderDetected(C2035707rU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1812390x9e c1812390x9e = C1812390x9e.LIZ;
        int i = event.LIZ;
        c1812390x9e.getClass();
        boolean z = true;
        if (i != -1 && i != 0 && i != 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XQBaseEffectSaveManager # setGender=");
        sb.append(i);
        sb.append(",isWomen=");
        if (i != 1) {
            z = false;
        }
        sb.append(z);
        C1814570xDA.LIZIZ("XQ_Toolline", StringBuilderCache.release(sb));
        C21015085a<Integer> c21015085a = C1812390x9e.LIZJ;
        Integer numValueOf = Integer.valueOf(i);
        Intrinsics.checkNotNullParameter(c21015085a, "<this>");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            c21015085a.setValue(numValueOf);
        } else {
            c21015085a.postValue(numValueOf);
        }
        InterfaceC1815200xEB interfaceC1815200xEB = C1812390x9e.LIZIZ;
        if (interfaceC1815200xEB == null) {
            return;
        }
        interfaceC1815200xEB.LIZ(Integer.valueOf(i), "key_xr_user_detect_gender");
    }
}
