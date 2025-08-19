package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0yTC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1862950yTC {
    SessionListUserActiveViewModel LIZ();

    void LIZJ(String str, Function1<? super Boolean, Unit> function1);

    void LIZLLL(String str);

    Context getContext();

    Conversation getConversation();

    C1758880vlL getExt();

    String getName();

    void refresh();
}
