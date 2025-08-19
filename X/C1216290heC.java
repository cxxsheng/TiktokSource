package X;

import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0heC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216290heC implements Observer<Pair<? extends Integer, ? extends Long>> {
    public final long a;
    public final Map<String, Object> b;
    public final IBulletContainer c;
    public MusicPlayHelper d;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        Long lValueOf;
        IBulletContainer iBulletContainer;
        IBulletContainer iBulletContainer2;
        Pair pair = (Pair) obj;
        if (pair != null) {
            if (((Number) pair.getSecond()).longValue() == -1 && (iBulletContainer2 = this.c) != null) {
                iBulletContainer2.onEvent(new IEvent(this) { // from class: X.0heF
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
                        Map<String, Object> map = this.b;
                        if (map != null) {
                            jSONObject.put("music_extra", C600602Ft.LIZIZ(map));
                        }
                        this.LIZ = jSONObject;
                    }
                });
            }
            if (((Number) pair.getSecond()).longValue() == this.a) {
                int iIntValue = ((Number) pair.getFirst()).intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue == 3 && (iBulletContainer = this.c) != null) {
                                iBulletContainer.onEvent(new IEvent(this) { // from class: X.0heF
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
                                        Map<String, Object> map = this.b;
                                        if (map != null) {
                                            jSONObject.put("music_extra", C600602Ft.LIZIZ(map));
                                        }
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
                        Map<String, Object> map = this.b;
                        if (map != null) {
                            jSONObject.put("music_extra", C600602Ft.LIZIZ(map));
                        }
                        MusicPlayHelper musicPlayHelper = this.d;
                        Long lValueOf2 = null;
                        if (musicPlayHelper != null && (interfaceC2194661Ao9LJ = musicPlayHelper.g.LJ()) != null && (lValueOf = Long.valueOf(interfaceC2194661Ao9LJ.getDuration())) != null) {
                            lValueOf2 = Long.valueOf(lValueOf.longValue() / 1000);
                        }
                        jSONObject.put("duration", lValueOf2);
                        EventBusWrapper.post(new C892830Yta(jSONObject));
                        IBulletContainer iBulletContainer3 = this.c;
                        if (iBulletContainer3 == null) {
                            return;
                        }
                        iBulletContainer3.onEvent(new IEvent(jSONObject) { // from class: X.0heG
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
                    IBulletContainer iBulletContainer4 = this.c;
                    if (iBulletContainer4 == null) {
                        return;
                    }
                    iBulletContainer4.onEvent(new IEvent(this) { // from class: X.0heD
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
                            Map<String, Object> map2 = this.b;
                            if (map2 != null) {
                                jSONObject2.put("music_extra", C600602Ft.LIZIZ(map2));
                            }
                            this.LIZ = jSONObject2;
                        }
                    });
                    return;
                }
                IBulletContainer iBulletContainer5 = this.c;
                if (iBulletContainer5 == null) {
                    return;
                }
                iBulletContainer5.onEvent(new IEvent(this) { // from class: X.0heE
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
                        Map<String, Object> map2 = this.b;
                        if (map2 != null) {
                            jSONObject2.put("music_extra", C600602Ft.LIZIZ(map2));
                        }
                        this.LIZ = jSONObject2;
                    }
                });
            }
        }
    }

    public C1216290heC(long j, Map<String, ? extends Object> map, IBulletContainer iBulletContainer) {
        this.a = j;
        this.b = map;
        this.c = iBulletContainer;
    }
}
