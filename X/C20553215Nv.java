package X;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.streak.api.StreakApi;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.impl.SteakImpl;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20553215Nv implements StreakApi {
    public static final C20553215Nv LIZIZ = new C20553215Nv();
    public final /* synthetic */ StreakApi LIZ;

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final String LIZJ(String str) {
        return this.LIZ.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final StreakUIConfigParams LIZLLL(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZLLL(context, str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final List<Conversation> LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJFF(Long l, String str) {
        this.LIZ.LJFF(l, str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final String LJI(Conversation conversation) {
        return this.LIZ.LJI(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJII(String str, StreakUIConfigParams streakUIConfig, Context context, Function3<? super String, ? super SpannableStringBuilder, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(streakUIConfig, "streakUIConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJII(str, streakUIConfig, context, function3);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final int LJIIIIZZ(String str) {
        return this.LIZ.LJIIIIZZ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC581370MkO LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final String LJIIJ(Conversation conversation) {
        return this.LIZ.LJIIJ(conversation);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1860930yPw LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJIIL(Activity activity, Conversation conversation, String str) {
        this.LIZ.LJIIL(activity, conversation, str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1730110v0w LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final boolean LJIILJJIL(String str) {
        return this.LIZ.LJIILJJIL(str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJIILL(String conversationId, Function1<? super C964840b6d, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJIILL(conversationId, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1861020yQ5 LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final List<String> LJIIZILJ(String str) {
        return this.LIZ.LJIIZILJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJIJ(String str, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJIJ(str, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final Pair<Integer, Integer> LJIJI(String str) {
        return this.LIZ.LJIJI(str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final StreakState LJIJJ(String str) {
        return this.LIZ.LJIJJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1726040uuN LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1754980vf3 LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final String LJJ(String level, StreakState state) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(state, "state");
        return this.LIZ.LJJ(level, state);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJI(String conversationId, Function3<? super Boolean, ? super Integer, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ.LJJI(conversationId, function3);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final Object LJJIFFI(String str, Continuation<? super Integer> continuation) {
        return this.LIZ.LJJIFFI(str, continuation);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final LiveData<C1705700uNZ> LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC555310LjS LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIIJ(String str) {
        this.LIZ.LJJIIJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1755010vf6 LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1862970yTE LJJIIZ() {
        return this.LIZ.LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIIZI(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ.LJJIIZI(info);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJ(C15NS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJJIJ(params);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJIIJI(StreakUIConfigParams streakUIConfig, String conversationId, Context context, Function3 function3) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(streakUIConfig, "streakUIConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJJIJIIJI(streakUIConfig, conversationId, context, function3);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final List<Conversation> LJJIJIIJIL() {
        return this.LIZ.LJJIJIIJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJIL(Context context, Conversation conversation, IMUser iMUser, Message message, Boolean bool, Boolean bool2, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJJIJIL(context, conversation, iMUser, message, bool, bool2, str, map);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJL(String conversationId, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ.LJJIJL(conversationId, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJLIJ(String str, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJJIJLIJ(str, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIL(String source, List messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJJIL(source, messages);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void preload(List<? extends Conversation> conversationList) {
        Intrinsics.checkNotNullParameter(conversationList, "conversationList");
        this.LIZ.preload(conversationList);
    }

    public C20553215Nv() {
        StreakApi streakApiLJJIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(StreakApi.class, false);
        if (serviceFromMap != null) {
            streakApiLJJIZ = (StreakApi) serviceFromMap;
        } else {
            streakApiLJJIZ = SteakImpl.LJJIZ();
        }
        this.LIZ = streakApiLJJIZ;
    }
}
