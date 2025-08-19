package X;

import android.app.Activity;
import android.content.Context;
import cn.everphoto.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0U4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC770570U4m {
    String LIZIZ();

    void LIZJ(Context context, String str, String str2, String str3, Function0 function0);

    NewMvItem LIZLLL(TemplateResponseItem templateResponseItem, int i);

    boolean LJ(String str);

    void LJFF(String str, C770580U4n c770580U4n);

    void LJI(long j, int i, Function2<? super String, ? super String, Unit> function2, Function3<? super Integer, ? super String, ? super String, Unit> function3);

    int LJII();

    void LJIIIIZZ(Activity activity, ShortVideoContext shortVideoContext, String str, Creation creation);

    Pair<Integer, Integer> LJIIIZ(int i, int i2, String str);

    C688680Qt5 LJIIJ();

    C770690U4y LJIIJJI(int i);

    void LJIIL(boolean z, long j, int i, boolean z2, Function2<? super String, ? super String, Unit> function2, Function3<? super Integer, ? super String, ? super String, Unit> function3);

    void LJIILIIL(DAVResource dAVResource, MapStringString mapStringString, C0UBR c0ubr);

    boolean LJIILJJIL(DAVResource dAVResource);

    String LJIILL();

    C0GU1 LJIILLIIL();

    String cutSameFeatureBits();
}
