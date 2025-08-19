package X;

import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0heH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216340heH implements Observer<Pair<? extends Integer, ? extends Long>> {
    public final long a;
    public final JSONObject b;
    public final IContextProvider<IBulletContainer> c;
    public MusicPlayHelper d;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        IBulletContainer iBulletContainerProvideInstance;
        IBulletContainer iBulletContainerProvideInstance2;
        IBulletContainer iBulletContainerProvideInstance3;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        Long lValueOf;
        IContextProvider<IBulletContainer> iContextProvider;
        IBulletContainer iBulletContainerProvideInstance4;
        IContextProvider<IBulletContainer> iContextProvider2;
        IBulletContainer iBulletContainerProvideInstance5;
        Pair pair = (Pair) obj;
        if (pair != null) {
            if (((Number) pair.getSecond()).longValue() == -1 && (iContextProvider2 = this.c) != null && (iBulletContainerProvideInstance5 = iContextProvider2.provideInstance()) != null) {
                iBulletContainerProvideInstance5.onEvent(new IEvent(this) { // from class: X.0heK
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "playMusicStop";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("music_extra", this.b);
                        this.LIZ = jSONObject;
                    }
                });
            }
            if (((Number) pair.getSecond()).longValue() == this.a) {
                int iIntValue = ((Number) pair.getFirst()).intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue == 3 && (iContextProvider = this.c) != null && (iBulletContainerProvideInstance4 = iContextProvider.provideInstance()) != null) {
                                iBulletContainerProvideInstance4.onEvent(new IEvent(this) { // from class: X.0heK
                                    public final JSONObject LIZ;

                                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                    public final String getName() {
                                        return "playMusicStop";
                                    }

                                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                    public final Object getParams() {
                                        return this.LIZ;
                                    }

                                    {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("music_extra", this.b);
                                        this.LIZ = jSONObject;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        String strValueOf = String.valueOf(this.a);
                        final JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id_str", strValueOf);
                        jSONObject.put("music_extra", this.b);
                        MusicPlayHelper musicPlayHelper = this.d;
                        Long lValueOf2 = null;
                        if (musicPlayHelper != null && (interfaceC2194661Ao9LJ = musicPlayHelper.g.LJ()) != null && (lValueOf = Long.valueOf(interfaceC2194661Ao9LJ.getDuration())) != null) {
                            lValueOf2 = Long.valueOf(lValueOf.longValue() / 1000);
                        }
                        jSONObject.put("duration", lValueOf2);
                        EventBusWrapper.post(new C892830Yta(jSONObject));
                        IContextProvider<IBulletContainer> iContextProvider3 = this.c;
                        if (iContextProvider3 == null || (iBulletContainerProvideInstance3 = iContextProvider3.provideInstance()) == null) {
                            return;
                        }
                        iBulletContainerProvideInstance3.onEvent(new IEvent(jSONObject) { // from class: X.0heL
                            public final JSONObject LIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "playMusicStart";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = jSONObject;
                            }
                        });
                        return;
                    }
                    IContextProvider<IBulletContainer> iContextProvider4 = this.c;
                    if (iContextProvider4 == null || (iBulletContainerProvideInstance2 = iContextProvider4.provideInstance()) == null) {
                        return;
                    }
                    iBulletContainerProvideInstance2.onEvent(new IEvent(this) { // from class: X.0heI
                        public final JSONObject LIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return "playMusicLoading";
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("music_extra", this.b);
                            this.LIZ = jSONObject2;
                        }
                    });
                    return;
                }
                IContextProvider<IBulletContainer> iContextProvider5 = this.c;
                if (iContextProvider5 == null || (iBulletContainerProvideInstance = iContextProvider5.provideInstance()) == null) {
                    return;
                }
                iBulletContainerProvideInstance.onEvent(new IEvent(this) { // from class: X.0heJ
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "playMusicEnd";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("music_extra", this.b);
                        this.LIZ = jSONObject2;
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1216340heH(long j, JSONObject jSONObject, IContextProvider<? extends IBulletContainer> iContextProvider) {
        this.a = j;
        this.b = jSONObject;
        this.c = iContextProvider;
    }
}
