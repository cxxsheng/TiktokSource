package X;

import Y.AConsumerS139S0100000_52;
import android.app.Activity;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.DefinitionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.model.VideoRef;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3J, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I3J {
    public final boolean LIZ;
    public DefinitionInfo LIZIZ;
    public Context LJ;
    public long LJFF;
    public RecyclerView.Adapter<RecyclerView.ViewHolder> LJIIJ;
    public C1737806kX LJIIJJI;
    public C1I3U LJIIL;
    public final List<DefinitionInfo> LIZJ = new ArrayList();
    public final HashMap<String, DefinitionInfo> LIZLLL = new HashMap<>();
    public final List<C1I3O> LJI = new ArrayList();
    public final HashMap<String, C1I3O> LJII = new HashMap<>();
    public final HashMap<String, C1I34> LJIIIIZZ = new HashMap<>();
    public final HashMap<String, C1I3C> LJIIIZ = new HashMap<>();

    public final void LIZIZ() {
        DataCenter dataCenter;
        Observable<List<EpisodeGroup>> playList;
        Observable<List<EpisodeGroup>> observableSubscribeOn;
        Observable<List<EpisodeGroup>> observableObserveOn;
        if (!this.LIZ) {
            InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
            if (interfaceC1669606YxLJ != null) {
                C1737806kX c1737806kX = this.LJIIJJI;
                if (c1737806kX != null) {
                    dataCenter = c1737806kX.dataCenter;
                } else {
                    dataCenter = null;
                }
                InterfaceC1679906bC interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(dataCenter);
                if (interfaceC1679906bCLIZ != null && (playList = interfaceC1679906bCLIZ.getPlayList()) != null && (observableSubscribeOn = playList.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    observableObserveOn.subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 39), 8), new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 40), 8));
                    return;
                }
                return;
            }
            return;
        }
        Iterator it = ((ArrayList) C1I32.LIZIZ()).iterator();
        while (it.hasNext()) {
            C1I3C cacheInfo = (C1I3C) it.next();
            List<String> list = C1I3I.LIZ;
            Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
            C1I3O c1i3o = new C1I3O();
            C1I3Z c1i3z = new C1I3Z();
            c1i3z.LIZ = cacheInfo;
            c1i3z.LIZIZ = C1704906fE.LIZIZ().getLocalPlayProgress(cacheInfo.LJIIJJI);
            c1i3o.LIZ = c1i3z;
            c1i3o.LIZLLL = 1;
            c1i3o.LIZJ = cacheInfo.LIZLLL;
            ((ArrayList) this.LJI).add(c1i3o);
            this.LJII.put(cacheInfo.LIZ, c1i3o);
            LJIIIIZZ(cacheInfo);
        }
        LJII();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088 A[PHI: r5
      0x0088: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String), (r5v5 java.lang.String) binds: [B:39:0x0085, B:11:0x0021, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r8 = this;
            java.util.List<X.1I3O> r0 = r8.LJI
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r7 = r0.iterator()
        L8:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r2 = r7.next()
            X.1I3O r2 = (X.C1I3O) r2
            X.1I3Z r1 = r2.LIZ
            r4 = 0
            if (r1 == 0) goto L84
            X.1I3C r0 = r1.LIZ
            if (r0 == 0) goto L84
            java.lang.String r5 = r0.LJII
        L1f:
            X.1I3C r0 = r1.LIZ
            if (r0 == 0) goto L88
            X.1I3S r0 = r0.LJIILIIL
            if (r0 == 0) goto L88
            int r0 = r0.LIZJ
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L2d:
            X.1I3Z r0 = r2.LIZ
            if (r0 == 0) goto L82
            X.1I3C r0 = r0.LIZ
            if (r0 == 0) goto L82
            long r0 = r0.LJIIJJI
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L3b:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "is_vs"
            java.lang.String r0 = "1"
            r3.put(r1, r0)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "vs_downloadlist_episode_id"
            r3.put(r0, r1)
            if (r6 == 0) goto L80
            int r0 = r6.intValue()
        L56:
            java.lang.String r1 = X.C1758806nv.LIZ(r0)
            java.lang.String r0 = "vs_download_status"
            r3.put(r0, r1)
            if (r5 != 0) goto L63
            java.lang.String r5 = ""
        L63:
            java.lang.String r0 = "vs_downloadlist_screen_clarity"
            r3.put(r0, r5)
            X.06kX r2 = r8.LJIIJJI
            if (r2 == 0) goto L7e
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r2.dataCenter
        L6e:
            java.lang.String r0 = "vs_video_download_status_show"
            if (r1 == 0) goto L7a
            if (r2 == 0) goto L76
            com.bytedance.ies.sdk.widgets.DataCenter r4 = r2.dataCenter
        L76:
            X.C1758806nv.LIZIZ(r4, r0, r3)
            goto L8
        L7a:
            X.C1758806nv.LIZJ(r0, r3)
            goto L8
        L7e:
            r1 = r4
            goto L6e
        L80:
            r0 = 0
            goto L56
        L82:
            r2 = r4
            goto L3b
        L84:
            r5 = r4
            if (r1 == 0) goto L88
            goto L1f
        L88:
            r6 = r4
            goto L2d
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I3J.LIZJ():void");
    }

    public final void LJII() {
        C1I3C c1i3c;
        String str;
        if (((ArrayList) this.LJI).isEmpty()) {
            C1I3U c1i3u = this.LJIIL;
            if (c1i3u != null) {
                c1i3u.onEmpty();
                return;
            }
            return;
        }
        if (this.LIZ) {
            LIZJ();
            HashMap map = new HashMap();
            Iterator it = ((ArrayList) this.LJI).iterator();
            while (it.hasNext()) {
                C1I3O c1i3o = (C1I3O) it.next();
                C1I3Z c1i3z = c1i3o.LIZ;
                if (c1i3z != null && (c1i3c = c1i3z.LIZ) != null && (str = c1i3c.LJ) != null) {
                    List arrayList = (List) map.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(str, arrayList);
                    }
                    arrayList.add(c1i3o);
                }
            }
            ((ArrayList) this.LJI).clear();
            for (Map.Entry entry : map.entrySet()) {
                entry.getKey();
                List list = (List) entry.getValue();
                String str2 = ((C1I3O) list.get(0)).LIZJ;
                C1I3O c1i3o2 = new C1I3O();
                c1i3o2.LIZJ = str2;
                c1i3o2.LIZLLL = 3;
                ((ArrayList) this.LJI).add(c1i3o2);
                ((ArrayList) this.LJI).addAll(list);
            }
        } else {
            List<String> list2 = C1I3I.LIZ;
            Iterator it2 = ((ArrayList) this.LJI).iterator();
            while (it2.hasNext()) {
                C1I3Z c1i3z2 = ((C1I3O) it2.next()).LIZ;
                if (c1i3z2 != null) {
                    List<DefinitionInfo> list3 = c1i3z2.LIZ.LJIIIIZZ;
                    HashMap<String, DefinitionInfo> map2 = this.LIZLLL;
                    Intrinsics.checkNotNullParameter(map2, "map");
                    if (list3 != null && !list3.isEmpty()) {
                        for (DefinitionInfo definitionInfo : list3) {
                            map2.put(definitionInfo.key, definitionInfo);
                        }
                    }
                }
            }
            Iterator<String> it3 = list2.iterator();
            while (it3.hasNext()) {
                DefinitionInfo definitionInfo2 = this.LIZLLL.get(it3.next());
                if (definitionInfo2 != null) {
                    ((ArrayList) this.LIZJ).add(definitionInfo2);
                }
            }
            Context context = this.LJ;
            DefinitionInfo definitionInfo3 = null;
            if (context != null) {
                String string = SharedPrefHelper.LIZJ(context.getApplicationContext(), "vs_cache_local_data").LIZ.getString("vs_definition_key", null);
                String string2 = SharedPrefHelper.LIZJ(context.getApplicationContext(), "vs_cache_local_data").LIZ.getString("vs_definition_text", null);
                DefinitionInfo definitionInfo4 = new DefinitionInfo();
                definitionInfo4.key = string;
                definitionInfo4.text = string2;
                this.LIZIZ = definitionInfo4;
            }
            DefinitionInfo definitionInfo5 = this.LIZIZ;
            if (definitionInfo5 == null || definitionInfo5.key == null) {
                if (!((ArrayList) this.LIZJ).isEmpty()) {
                    Iterator<String> it4 = C1I3I.LIZIZ.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            String next = it4.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            definitionInfo3 = this.LIZLLL.get(next);
                            if (definitionInfo3 != null) {
                                break;
                            }
                        } else {
                            definitionInfo3 = (DefinitionInfo) ((ArrayList) this.LIZJ).get(0);
                            break;
                        }
                    }
                }
                this.LIZIZ = definitionInfo3;
            }
            Iterator it5 = ((ArrayList) this.LJI).iterator();
            while (it5.hasNext()) {
                C1I3Z c1i3z3 = ((C1I3O) it5.next()).LIZ;
                if (c1i3z3 != null) {
                    C1I3C c1i3c2 = c1i3z3.LIZ;
                    if (c1i3c2.LJIILIIL.LIZJ == 0) {
                        List<String> list4 = C1I3I.LIZ;
                        c1i3c2.LJII = C1I3I.LJ(this.LIZIZ, c1i3c2);
                        C1I3C c1i3c3 = c1i3z3.LIZ;
                        c1i3c3.LJIILIIL.LIZIZ = C1I3I.LJFF(c1i3c3.LJII, c1i3c3);
                    }
                }
            }
            LIZJ();
            C1I3O c1i3o3 = new C1I3O();
            c1i3o3.LIZLLL = 0;
            ((ArrayList) this.LJI).add(0, c1i3o3);
            C1I3O c1i3o4 = new C1I3O();
            c1i3o4.LIZLLL = 2;
            ((ArrayList) this.LJI).add(c1i3o4);
        }
        C1I3U c1i3u2 = this.LJIIL;
        if (c1i3u2 != null) {
            c1i3u2.onSuccess();
        }
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.LJIIJ;
        if (adapter == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public final void LIZ(String str) {
        C1I3O c1i3o = this.LJII.get(str);
        if (c1i3o == null) {
            return;
        }
        ((ArrayList) c1i3o.LJ).clear();
        c1i3o.LJFF = 0;
    }

    public final void LJFF(int i) {
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.LJIIJ;
        if (adapter != null) {
            adapter.notifyItemRemoved(i);
        }
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = this.LJIIJ;
        if (adapter2 != null) {
            adapter2.notifyItemRangeChanged(i, ((ArrayList) this.LJI).size());
        }
    }

    public C1I3J(boolean z) {
        this.LIZ = z;
    }

    public final void LJIIJ(C1I3C c1i3c) {
        if (c1i3c.LJIILL == 3) {
            C1741306l6.LIZIZ("该节目暂时无法下载", 0);
            return;
        }
        LJ("download_pause", c1i3c);
        String mVideoId = c1i3c.LIZ;
        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
        C1I3B c1i3bLIZLLL = C1I3B.LIZLLL();
        if (c1i3bLIZLLL.a.containsKey(mVideoId)) {
            c1i3bLIZLLL.c.LIZLLL(mVideoId);
        }
    }

    public final void LJI(int i) {
        if (i >= ((ArrayList) this.LJI).size()) {
            return;
        }
        C1I3Z c1i3z = ((C1I3O) ((ArrayList) this.LJI).get(i)).LIZ;
        if (c1i3z != null) {
            this.LJIIIZ.remove(c1i3z.LIZ.LIZ);
            this.LJIIIIZZ.remove(c1i3z.LIZ.LIZ);
            C1I32 c1i32 = C1I32.LIZ;
            String mVideoId = c1i3z.LIZ.LIZ;
            Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
            c1i32.cancelDownload(mVideoId);
            C1I3S c1i3s = c1i3z.LIZ.LJIILIIL;
            c1i3s.LIZJ = 0;
            c1i3s.LIZ = 0L;
        }
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.LJIIJ;
        if (adapter != null) {
            adapter.notifyItemChanged(i);
        }
    }

    public final void LJIIIIZZ(C1I3C c1i3c) {
        String mVideoId = c1i3c.LIZ;
        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
        C1I34 c1i3n = this.LJIIIIZZ.get(c1i3c.LIZ);
        if (c1i3n == null) {
            c1i3n = new C1I3N(this);
            String str = c1i3c.LIZ;
            if (str != null) {
                this.LJIIIIZZ.put(str, c1i3n);
            }
        }
        C1I34 iDownloaderListener = c1i3n;
        Intrinsics.checkNotNullParameter(iDownloaderListener, "iDownloaderListener");
        C1I3B.LIZLLL().LJI(mVideoId, iDownloaderListener);
        if (this.LJIIIZ.get(c1i3c.LIZ) == null) {
            C1I3C c1i3c2 = new C1I3C();
            C1I3I.LIZ(c1i3c, c1i3c2);
            this.LJIIIZ.put(c1i3c.LIZ, c1i3c2);
        }
    }

    public final void LJIIIZ(C1I3C c1i3c) {
        String str;
        boolean z;
        DataCenter dataCenter;
        Episode episodeLIZ;
        Context context;
        String str2;
        if (c1i3c.LJIILL == 3) {
            C1741306l6.LIZIZ("该节目暂时无法下载", 0);
            return;
        }
        if (c1i3c.LJIILIIL.LIZJ == 0) {
            String str3 = c1i3c.LJII;
            DefinitionInfo definitionInfo = this.LIZIZ;
            String str4 = null;
            if (definitionInfo != null) {
                str = definitionInfo.key;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str3, str) && (context = this.LJ) != null) {
                DefinitionInfo definitionInfo2 = this.LIZLLL.get(c1i3c.LJII);
                if (definitionInfo2 == null || (str2 = definitionInfo2.text) == null) {
                    str2 = c1i3c.LJII;
                }
                String string = context.getString(R.string.__res_0x7f11b2c1);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object[] objArr = new Object[2];
                DefinitionInfo definitionInfo3 = this.LIZIZ;
                if (definitionInfo3 != null) {
                    str4 = definitionInfo3.text;
                }
                objArr[0] = str4;
                objArr[1] = str2;
                String str5 = String.format(string, Arrays.copyOf(objArr, 2));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                C1741306l6.LIZIZ(str5, 0);
            }
            C1737806kX c1737806kX = this.LJIIJJI;
            if (c1737806kX != null && (dataCenter = c1737806kX.dataCenter) != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && episodeLIZ.notReportPV) {
                z = true;
            } else {
                z = false;
            }
            HashMap map = new HashMap();
            String str6 = c1i3c.LJIIJ;
            if (str6 == null) {
                str6 = "";
            }
            map.put("item_id", str6);
            map.put("download_delta", ProfileManager.VERSION);
            map.put("source", "0");
            map.put("stats_channel", "download");
            InterfaceC1725306iW interfaceC1725306iWLIZ = C1739306km.LIZ();
            if (interfaceC1725306iWLIZ != null) {
                interfaceC1725306iWLIZ.LIZLLL(map, z);
            }
            LJ("download", c1i3c);
        } else {
            LJ("continue_download_click", c1i3c);
        }
        C1I34 c1i3n = this.LJIIIIZZ.get(c1i3c.LIZ);
        if (c1i3n == null) {
            c1i3n = new C1I3N(this);
            String str7 = c1i3c.LIZ;
            if (str7 != null) {
                this.LJIIIIZZ.put(str7, c1i3n);
            }
        }
        C1I34 iDownloaderListener = c1i3n;
        Intrinsics.checkNotNullParameter(iDownloaderListener, "iDownloaderListener");
        VideoRef videoRef = c1i3c.LJIIIZ;
        if (videoRef == null) {
            c1i3c.LJIIIZ = (VideoRef) ((HashMap) C1I32.LIZIZ).get(c1i3c.LIZ);
        } else {
            String str8 = c1i3c.LIZ;
            if (str8 != null) {
                ((HashMap) C1I32.LIZIZ).put(str8, videoRef);
            }
        }
        C1I3B.LIZLLL().LJI(c1i3c.LIZ, iDownloaderListener);
        final C1I3B c1i3bLIZLLL = C1I3B.LIZLLL();
        c1i3bLIZLLL.getClass();
        final C1I3C[] c1i3cArr = {c1i3c};
        Runnable runnable = new Runnable() { // from class: X.1I3H
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b = true;
            public final /* synthetic */ C1I34 c = null;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity;
                if (c1i3bLIZLLL.e == null) {
                    return;
                }
                if (NetworkUtils.LJFF(C442650HHg.LIZ())) {
                    c1i3bLIZLLL.LIZ(c1i3cArr, this.b, this.c);
                    return;
                }
                final C1I3B c1i3b = c1i3bLIZLLL;
                if (c1i3b.h) {
                    c1i3b.LIZ(c1i3cArr, this.b, this.c);
                    return;
                }
                final C1I3C[] c1i3cArr2 = c1i3cArr;
                final boolean z2 = this.b;
                final C1I34 c1i34 = this.c;
                WeakReference<Activity> weakReference = ActivityUtil.LIZIZ;
                if (weakReference != null && (activity = weakReference.get()) != null && !activity.isFinishing()) {
                    c1i3b.i = C1452990nny.LIZ(activity, new InterfaceC1818706xa() { // from class: X.1I3R
                        @Override // X.InterfaceC1818706xa
                        public final void LIZ(CommonAlertDialog commonAlertDialog) {
                            c1i3b.i.dismiss();
                        }
                    }, new InterfaceC1818706xa() { // from class: X.1I3Q
                        @Override // X.InterfaceC1818706xa
                        public final void LIZ(CommonAlertDialog commonAlertDialog) {
                            C1I3B c1i3b2 = c1i3b;
                            c1i3b2.LIZ(c1i3cArr2, z2, c1i34);
                            c1i3b2.h = true;
                        }
                    });
                }
            }
        };
        c1i3bLIZLLL.LIZIZ();
        runnable.run();
    }

    public final void LIZLLL(String str, String str2) {
        HashMap map = new HashMap();
        if (str2 == null) {
            str2 = "";
        }
        map.put("vs_download_screen_clarity", str2);
        C1737806kX c1737806kX = this.LJIIJJI;
        DataCenter dataCenter = null;
        if (c1737806kX != null && c1737806kX.dataCenter != null) {
            if (c1737806kX != null) {
                dataCenter = c1737806kX.dataCenter;
            }
            C1758806nv.LIZIZ(dataCenter, str, map);
            return;
        }
        C1758806nv.LIZJ(str, map);
    }

    public final void LJ(String str, C1I3C c1i3c) {
        HashMap map = new HashMap();
        map.put("download_method", "click_download_icon");
        String str2 = c1i3c.LJII;
        if (str2 == null) {
            str2 = "";
        }
        map.put("vs_download_screen_clarity", str2);
        map.put("vs_download_episode_id", String.valueOf(c1i3c.LJIIJJI));
        map.put("download_vs_ep_group_id", c1i3c.LJ);
        C1737806kX c1737806kX = this.LJIIJJI;
        DataCenter dataCenter = null;
        if (c1737806kX != null && c1737806kX.dataCenter != null) {
            if (c1737806kX != null) {
                dataCenter = c1737806kX.dataCenter;
            }
            C1758806nv.LIZIZ(dataCenter, str, map);
            return;
        }
        C1758806nv.LIZJ(str, map);
    }

    public static void LJIIJJI(C1I3J c1i3j, C1I3C c1i3c) {
        C1I3Z c1i3z;
        C1I3C c1i3c2 = c1i3j.LJIIIZ.get(c1i3c.LIZ);
        if (c1i3c2 != null) {
            if (!Intrinsics.areEqual(c1i3c2, c1i3c)) {
                C1I3S downloadInfo = c1i3c.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(downloadInfo, "downloadInfo");
                C1I3S downloadInfo2 = c1i3c2.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(downloadInfo2, "downloadInfo");
                C1I3I.LIZIZ(downloadInfo, downloadInfo2);
            }
            C1I3O c1i3o = c1i3j.LJII.get(c1i3c.LIZ);
            if (c1i3o != null && (c1i3z = c1i3o.LIZ) != null) {
                C1I3S downloadInfo3 = c1i3c.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(downloadInfo3, "downloadInfo");
                C1I3S downloadInfo4 = c1i3z.LIZ.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(downloadInfo4, "downloadInfo");
                C1I3I.LIZIZ(downloadInfo3, downloadInfo4);
                if (c1i3o.LJFF > 1) {
                    int iIndexOf = ((ArrayList) c1i3j.LJI).indexOf(c1i3o);
                    List<Object> list = c1i3o.LJ;
                    RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = c1i3j.LJIIJ;
                    if (adapter != null) {
                        adapter.notifyItemChanged(iIndexOf, list);
                        return;
                    }
                    return;
                }
                int iIndexOf2 = ((ArrayList) c1i3j.LJI).indexOf(c1i3o);
                RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = c1i3j.LJIIJ;
                if (adapter2 == null) {
                    return;
                }
                adapter2.notifyItemChanged(iIndexOf2, null);
            }
        }
    }
}
