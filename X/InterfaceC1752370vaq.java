package X;

import android.content.Context;
import com.bd.im.model.IIMContact;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0vaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1752370vaq {
    boolean LIZ();

    boolean LIZIZ();

    void LIZJ(Context context, SharePackage sharePackage, IMContact iMContact, Function1 function1);

    boolean LIZLLL();

    boolean LJ(Aweme aweme, String str);

    IMContact LJFF();

    String LJI();

    void LJII(Context context);

    void LJIIIIZZ(IIMContact iIMContact, String str, String str2, String str3);

    String LJIIIZ();

    void LJIIJ(String str, IIMContact iIMContact, String str2, String str3, Function1<? super C1745370vPY, Unit> function1);

    String getDefaultConversationId();
}
