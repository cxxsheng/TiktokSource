package X;

import Y.AConsumerS139S0100000_52;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.livesdk.chatroom.replay.cache.download.DownloadApi;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1I38, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I38 {
    public C1I35 LJ;
    public final Map<String, C1I3A> LIZIZ = new LinkedHashMap();
    public final LinkedList<C1I3A> LIZJ = new LinkedList<>();
    public boolean LJFF = false;
    public final int LIZ = 1;
    public final C1I3A[] LIZLLL = new C1I3A[1];

    public C1I38() {
        C19849712ei.LIZLLL().LIZJ(C442650HHg.LIZ());
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.1I37] */
    public final void LIZIZ() {
        if (!this.LIZJ.isEmpty()) {
            for (C1I3A c1i3a : this.LIZLLL) {
                if (c1i3a == null) {
                    for (final int i = 0; i < this.LIZ; i++) {
                        if (this.LIZLLL[i] == null) {
                            int size = this.LIZJ.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                final C1I3A c1i3a2 = this.LIZJ.get(i2);
                                if (c1i3a2 != null && c1i3a2.e != 2) {
                                    this.LIZJ.remove(i2);
                                    c1i3a2.a = i;
                                    this.LIZLLL[i] = c1i3a2;
                                    final C1I35 c1i35 = this.LJ;
                                    ?? r8 = new C1I36(c1i3a2, c1i35) { // from class: X.1I37
                                        @Override // X.InterfaceC19850612er
                                        public final void LIZ() {
                                            if (this.b != null) {
                                                C19849712ei c19849712eiLIZLLL = C19849712ei.LIZLLL();
                                                Task task = this.b.f;
                                                if (task == null) {
                                                    c19849712eiLIZLLL.getClass();
                                                } else {
                                                    synchronized (c19849712eiLIZLLL.LJI) {
                                                        ((HashMap) c19849712eiLIZLLL.LJI).remove(task);
                                                    }
                                                }
                                                C1I3A c1i3a3 = this.b;
                                                int i3 = c1i3a3.e;
                                                if (i3 != 7 && i3 != 2) {
                                                    c1i3a3.LIZJ(2);
                                                    C1I35 c1i352 = this.a;
                                                    if (c1i352 != null) {
                                                        ((C1I33) c1i352).LIZLLL(this.b.LIZ());
                                                    }
                                                }
                                            }
                                            C1I38 c1i38 = this.f;
                                            c1i38.LIZLLL[i] = null;
                                            c1i38.LIZIZ();
                                        }

                                        @Override // X.InterfaceC19850612er
                                        public final void LJFF() {
                                            C1I3C c1i3c;
                                            C1I3A c1i3a3 = this.b;
                                            if (c1i3a3 != null && this.a != null) {
                                                c1i3a3.LIZJ(4);
                                                ((C1I33) this.a).LIZ(this.b.LIZ());
                                            }
                                            try {
                                                JSONObject jSONObject = new JSONObject();
                                                C1I3A c1i3a4 = this.b;
                                                if (c1i3a4 != null && (c1i3c = c1i3a4.b) != null) {
                                                    jSONObject.put("video_info", c1i3c.toString());
                                                }
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.rep2.ca.do.CallbackAdapter", "ocan1", "java/lang/Throwable", ProfileManager.VERSION);
                                            }
                                            C1I38 c1i38 = this.f;
                                            c1i38.LIZLLL[i] = null;
                                            c1i38.LIZIZ.remove(c1i3a2.LIZ());
                                            this.f.LIZIZ();
                                        }

                                        @Override // X.InterfaceC19850612er
                                        public final void LIZLLL(Task task, Map<String, String> map) {
                                            C1I3C c1i3c;
                                            C1I3A c1i3a3 = this.b;
                                            if (c1i3a3 != null && (c1i3c = c1i3a3.b) != null) {
                                                if (c1i3c.LJIILIIL.LIZIZ > 0) {
                                                    System.currentTimeMillis();
                                                    this.b.LIZJ(5);
                                                    C1I35 c1i352 = this.a;
                                                    if (c1i352 != null) {
                                                        ((C1I33) c1i352).LIZIZ(-1L, this.b.LIZ());
                                                    }
                                                } else {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(C1I3B.LIZLLL().f);
                                                    sb.append(c1i3a3.b.LIZ);
                                                    final String strRelease = StringBuilderCache.release(sb);
                                                    if (!TextUtils.isEmpty(strRelease)) {
                                                        new ThreadPlus() { // from class: X.0H0v
                                                            public CallbackRunnable _d_p;

                                                            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                                                            public final void run() {
                                                                String str = strRelease;
                                                                long length = -1;
                                                                if (!TextUtils.isEmpty(str)) {
                                                                    File file = new File(str);
                                                                    if (file.exists()) {
                                                                        length = file.length();
                                                                    }
                                                                }
                                                                Message messageObtain = Message.obtain();
                                                                messageObtain.what = 110;
                                                                messageObtain.obj = Long.valueOf(length);
                                                                this.c.sendMessage(messageObtain);
                                                            }

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(true);
                                                            }
                                                        }.start();
                                                    }
                                                }
                                            }
                                            C1I38 c1i38 = this.f;
                                            c1i38.LIZLLL[i] = null;
                                            c1i38.LIZIZ.remove(c1i3a2.LIZ());
                                            this.f.LIZIZ();
                                        }

                                        @Override // X.InterfaceC19850612er
                                        public final boolean LIZIZ(Task task, int i3, Map<String, String> map) {
                                            boolean z;
                                            int i4;
                                            C1I3C c1i3c;
                                            try {
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObject.put("error_code", i3);
                                                C1I3A c1i3a3 = this.b;
                                                if (c1i3a3 != null && (c1i3c = c1i3a3.b) != null) {
                                                    jSONObject.put("video_info", c1i3c.toString());
                                                }
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.rep2.ca.do.CallbackAdapter", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
                                            }
                                            C1I3A c1i3a4 = this.b;
                                            if (c1i3a4 != null && (i4 = c1i3a4.e) != 7 && i4 != 2) {
                                                c1i3a4.LIZJ(6);
                                                C1I35 c1i352 = this.a;
                                                if (c1i352 != null) {
                                                    ((C1I33) c1i352).LIZ.LJFF(this.b.LIZ(), i3);
                                                }
                                            }
                                            this.f.LIZLLL[i] = null;
                                            C1I3B c1i3bLIZLLL = C1I3B.LIZLLL();
                                            if (c1i3bLIZLLL.j != NetworkUtils.LIZIZ(C442650HHg.LIZ(), c1i3bLIZLLL.l)) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            Boolean boolValueOf = Boolean.valueOf(z);
                                            Intrinsics.checkNotNullExpressionValue(boolValueOf, "isNetWorkChanged(...)");
                                            if (!boolValueOf.booleanValue()) {
                                                C1I38 c1i38 = this.f;
                                                if (!c1i38.LJFF) {
                                                    c1i38.LIZIZ();
                                                }
                                            }
                                            return false;
                                        }
                                    };
                                    int i3 = c1i3a2.c + 1;
                                    c1i3a2.c = i3;
                                    c1i3a2.LIZJ(1);
                                    C1I35 c1i352 = this.LJ;
                                    if (c1i352 != null) {
                                        C1I3S c1i3s = c1i3a2.b.LJIILIIL;
                                        long j = c1i3s.LIZIZ;
                                        long j2 = 0;
                                        if (j != 0) {
                                            j2 = (int) ((c1i3s.LIZ * 100) / j);
                                        }
                                        String strLIZ = c1i3a2.LIZ();
                                        int i4 = (int) j2;
                                        C1I3S c1i3s2 = c1i3a2.b.LJIILIIL;
                                        ((C1I33) c1i352).LIZJ(strLIZ, i4, 0.0f, c1i3s2.LIZ, c1i3s2.LIZIZ);
                                    }
                                    C1I3G c1i3g = new C1I3G(this, c1i3a2, i, i3, r8);
                                    c1i3a2.d = true;
                                    c1i3a2.g = c1i3g;
                                    if (c1i3a2.b.LJIIIZ == null && AnonymousClass0701.LJIILIIL().getService(DownloadApi.class) != null) {
                                        Object objProvideService = VSScopeUtil.INSTANCE.provideService(C1727706iu.class);
                                        Intrinsics.checkNotNull(objProvideService);
                                        Observable<C941030aUE<Episode>> observableRefreshVideo = ((DownloadApi) ((C1727706iu) objProvideService).getService(DownloadApi.class)).refreshVideo(Long.valueOf(c1i3a2.b.LJIIJJI));
                                        if (observableRefreshVideo != null) {
                                            observableRefreshVideo.subscribe(new AConsumerS139S0100000_52(c1i3a2, 29), new AConsumerS139S0100000_52(c1i3a2, 30));
                                        }
                                    } else {
                                        c1i3a2.LIZIZ();
                                    }
                                }
                            }
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    public final void LIZLLL(String str) {
        C1I3A c1i3a = (C1I3A) ((LinkedHashMap) this.LIZIZ).get(str);
        if (c1i3a != null) {
            int i = c1i3a.e;
            if (i == 1) {
                if (c1i3a.d) {
                    c1i3a.LIZJ(2);
                    C1I35 c1i35 = this.LJ;
                    if (c1i35 != null) {
                        ((C1I33) c1i35).LIZLLL(c1i3a.LIZ());
                    }
                    this.LIZLLL[c1i3a.a] = null;
                    LIZIZ();
                    return;
                }
                C19849712ei c19849712eiLIZLLL = C19849712ei.LIZLLL();
                Task task = c1i3a.f;
                if (task != null) {
                    RunnableC19850812et runnableC19850812etLIZLLL = c19849712eiLIZLLL.LIZLLL.LIZLLL(task);
                    if (runnableC19850812etLIZLLL == null) {
                        return;
                    }
                    runnableC19850812etLIZLLL.LJIILIIL(3, null);
                    return;
                }
                c19849712eiLIZLLL.getClass();
                return;
            }
            if (i != 3) {
                return;
            }
            c1i3a.LIZJ(2);
            C1I35 c1i352 = this.LJ;
            if (c1i352 == null) {
                return;
            }
            ((C1I33) c1i352).LIZLLL(c1i3a.LIZ());
        }
    }

    public final void LIZ(List<C1I3C> list, boolean z) {
        this.LJFF = false;
        if (list.size() != 0) {
            for (C1I3C c1i3c : list) {
                if (c1i3c != null && c1i3c.LJIILIIL.LIZJ != 5) {
                    if (this.LIZIZ.containsKey(c1i3c.LIZ)) {
                        C1I3A c1i3a = (C1I3A) ((LinkedHashMap) this.LIZIZ).get(c1i3c.LIZ);
                        if (c1i3a != null) {
                            LIZJ(z, c1i3a, c1i3c);
                        }
                    } else {
                        C1I3A c1i3a2 = new C1I3A(c1i3c);
                        this.LIZIZ.put(c1i3c.LIZ, c1i3a2);
                        LIZJ(z, c1i3a2, c1i3c);
                    }
                } else {
                    C1I35 c1i35 = this.LJ;
                    C1I33 c1i33 = (C1I33) c1i35;
                    c1i33.LIZIZ(c1i3c.LJIILIIL.LIZIZ, c1i3c.LIZ);
                }
            }
        }
    }

    public final void LIZJ(boolean z, C1I3A c1i3a, C1I3C c1i3c) {
        int i;
        if (c1i3a.e != 1) {
            if (z) {
                i = 3;
            } else {
                i = 2;
            }
            c1i3a.LIZJ(i);
            C1I35 c1i35 = this.LJ;
            if (c1i35 != null) {
                if (z) {
                    ((C1I33) c1i35).LJ(c1i3c.LIZ);
                } else {
                    ((C1I33) c1i35).LIZLLL(c1i3c.LIZ);
                }
            }
            this.LIZIZ.put(c1i3a.LIZ(), c1i3a);
            this.LIZJ.clear();
            Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
            while (it.hasNext()) {
                C1I3A c1i3a2 = (C1I3A) ((Map.Entry) it.next()).getValue();
                if (c1i3a2 != null && c1i3a2.e == 3) {
                    this.LIZJ.add(c1i3a2);
                }
            }
            LIZIZ();
        }
    }
}
