package X;

import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import java.util.List;
import java.util.Map;

/* renamed from: X.19Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21581719Rk extends InterfaceC860503Hs, InterfaceC547400LSd {
    C19SC provideCommonConfigInterceptor();

    List<C19S5> provideEventListener(MensaContext mensaContext);

    List<C19TB> provideObserver();

    /* synthetic */ Map<String, Integer> providePriorityInfo();

    /* synthetic */ Map<String, String> providePrioritySceneInfo();

    List<MensaTransformParent> provideTransforms(MensaContext mensaContext);
}
