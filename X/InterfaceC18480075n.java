package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.075n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC18480075n {
    void LIZ(Context context, String str, Map map);

    void LIZIZ(Context context, Uri uri, Bundle bundle);

    void LIZJ(FragmentActivity fragmentActivity, Fragment fragment, boolean z);

    void LIZLLL(Context context, IRoom iRoom, Bundle bundle);

    void LJFF(Activity activity, Function1 function1);

    boolean LJII();

    boolean LJIIIIZZ();

    void LLIIII(Context context, String str);

    C0ZNX getColorWeakModelEffectInfo();

    void handleSchema(Context context, Uri uri);

    boolean isNeedProtectUnderage();

    void startLive(Context context, long j, Bundle bundle);
}
