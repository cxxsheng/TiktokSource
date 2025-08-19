package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;

/* renamed from: X.0yKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1857730yKm {
    Function5<View, View, Integer, Integer, Map<String, String>, Unit> LIZ();

    UnreadState LIZIZ();

    void LIZLLL(Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5);

    String LJFF();

    AppImageUri getAvatar();

    ContentState getContent();

    String getId();

    String getTitle();

    int getType();
}
