package X;

import Y.AOSubscribeS780S0100000_42;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.link.player.MultiPlayerScene;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.android.live.revlink.impl.multianchor.feed.bridge.FeedMultiBridgePresenter;
import com.bytedance.android.live.revlink.impl.multianchor.feed.widget.FeedMultiWidget;
import com.bytedance.android.live.revlink.impl.pk.ui.IMProgressBarLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17Ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028417Ap extends FrameLayout implements C17M1 {
    public final InterfaceC21036817Dv a;
    public final C21031517Bu b;
    public final C171D c;
    public final C21029017Av d;
    public final C21028617Ar e;
    public final FeedMultiWidget f;
    public boolean g;
    public Integer h;
    public Integer i;
    public Integer j;
    public Integer k;
    public final AnonymousClass1764 l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC654510Pf4 f4413m;

    @Override // X.C17M1
    public final void LIZ(C21042117Fw c21042117Fw) {
    }

    @Override // X.C17M1
    public final void LJ() {
    }

    @Override // X.C17M1
    public final void LJJJJJ() {
    }

    @Override // X.C17M1
    public String getFeedViewName() {
        return "RevMultiAnchorFeedView";
    }

    @Override // X.C17M1
    public C04QN getIPkFeedView() {
        return null;
    }

    public C17EZ getIMultiFeedView() {
        return this.f;
    }

    @Override // X.C17M1
    public InterfaceC654510Pf4 getKtvComponentFeedView() {
        return this.f4413m;
    }

    public List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    @Override // X.C17M1
    public final Observable<C17C4> LJJIJIL() {
        Observable<C17C4> observableCreate = Observable.create(new AOSubscribeS780S0100000_42(this, 6));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.C17M1
    public List<String> getImCacheTags() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("FeedMultiLinkTimeCacheUnit");
        return arrayList;
    }

    @Override // X.C17M1
    public final void LIZIZ() {
        if (this.g) {
            return;
        }
        FeedMultiWidget feedMultiWidget = this.f;
        if (feedMultiWidget != null) {
            C17B1 c17b1 = feedMultiWidget.e.LIZLLL;
            c17b1.LIZLLL = true;
            C17D9 c17d9 = c17b1.LIZ.LJ;
            if (c17d9 != null) {
                c17b1.LIZJ(c17d9);
            }
            c17b1.LIZ(c17b1.LJIILL);
            C17AV c17av = feedMultiWidget.i;
            if (c17av != null) {
                c17av.LJI = true;
                if (!c17av.LJ()) {
                    c17av.LIZLLL();
                }
            }
            C21223317um.LIZJ(4, "FeedMultiWidget", "onSelect", null);
            feedMultiWidget.f6096m = true;
            feedMultiWidget.LIZIZ();
        }
        this.g = true;
    }

    @Override // X.C17M1
    public final void LJIIIZ() {
        FeedMultiWidget feedMultiWidget = this.f;
        if (feedMultiWidget != null) {
            feedMultiWidget.n = false;
            feedMultiWidget.LJ();
            if (AnonymousClass1703.LIZ.LIZ()) {
                C17BK c17bk = feedMultiWidget.e.LIZIZ;
                c17bk.LIZ.LIZ();
                c17bk.LIZIZ.LIZ();
                c17bk.LIZLLL.LIZ();
                c17bk.LIZJ.LIZ();
            }
            C21223317um.LIZJ(4, "FeedMultiWidget", "onPause", null);
        }
    }

    @Override // X.C17M1
    public final void LJIJI() {
        FeedMultiWidget feedMultiWidget = this.f;
        if (feedMultiWidget != null) {
            C21223317um.LIZJ(4, "FeedMultiWidget", "onResume", null);
            feedMultiWidget.n = true;
            feedMultiWidget.LIZIZ();
            C17B1 c17b1 = feedMultiWidget.e.LIZLLL;
            c17b1.LIZ(c17b1.LJIILL);
            C17AV c17av = feedMultiWidget.i;
            if (c17av != null) {
                c17av.LIZLLL();
            }
        }
    }

    @Override // X.C17M1
    public final void onViewHolderUnSelected() {
        if (!this.g) {
            return;
        }
        FeedMultiWidget feedMultiWidget = this.f;
        if (feedMultiWidget != null) {
            IMProgressBarLayout iMProgressBarLayout = feedMultiWidget.h.i.LIZLLL;
            if (iMProgressBarLayout != null) {
                iMProgressBarLayout.setVisibility(4);
            }
            C17BR c17br = feedMultiWidget.e;
            C17BK c17bk = c17br.LIZIZ;
            c17bk.LIZ.LIZ();
            c17bk.LIZIZ.LIZ();
            c17bk.LIZJ.LIZ();
            c17bk.LIZLLL.LIZ();
            C17B1 c17b1 = c17br.LIZLLL;
            c17b1.LIZLLL = false;
            if (c17b1.LIZ.LJ != null && c17b1.LJFF) {
                c17b1.LJFF = false;
            }
            c17b1.LIZJ.clear();
            C17AV c17av = feedMultiWidget.i;
            if (c17av != null) {
                c17av.LJI = false;
                if (!c17av.LJ()) {
                    c17av.LIZJ();
                }
            }
            feedMultiWidget.f6096m = false;
            if (!((Boolean) feedMultiWidget.p.getValue()).booleanValue()) {
                feedMultiWidget.LJ();
            }
            C21223317um.LIZJ(4, "FeedMultiWidget", "onUnSelect", null);
        }
        this.g = false;
    }

    @Override // X.C17M1
    public final void reset() {
        MediatorLiveData playerEvent;
        MutableLiveData<C17C4> mutableLiveData;
        C21028617Ar c21028617Ar = this.e;
        if (c21028617Ar != null) {
            C21029017Av c21029017Av = c21028617Ar.LIZ;
            c21029017Av.LJ = null;
            c21029017Av.LJFF = null;
            c21029017Av.LJI = null;
            C21031617Bv c21031617Bv = c21029017Av.LJII;
            c21031617Bv.LIZ = null;
            c21031617Bv.LIZIZ = null;
            c21028617Ar.LIZIZ();
            c21028617Ar.LJ = false;
        }
        FeedMultiWidget feedMultiWidget = this.f;
        if (feedMultiWidget != null) {
            C21028017Al c21028017Al = feedMultiWidget.f;
            if (c21028017Al != null && (mutableLiveData = c21028017Al.LJIIIIZZ) != null) {
                mutableLiveData.setValue(new C17C4(0, 29));
            }
            feedMultiWidget.g.LJIIIZ.removeObserver(feedMultiWidget.r);
            IMProgressBarLayout iMProgressBarLayout = feedMultiWidget.h.i.LIZLLL;
            if (iMProgressBarLayout != null) {
                iMProgressBarLayout.setVisibility(4);
            }
            feedMultiWidget.h.s = null;
            C17AV c17av = feedMultiWidget.i;
            if (c17av != null) {
                c17av.LIZJ();
            }
            C21028117Am c21028117Am = feedMultiWidget.g;
            C17BR c17br = c21028117Am.LIZ;
            C17BK c17bk = c17br.LIZIZ;
            c17bk.LJFF = null;
            c17bk.LJI = null;
            c17bk.LJII = null;
            c17br.LIZLLL.LJIIJJI = null;
            FeedMultiBridgePresenter feedMultiBridgePresenter = c21028117Am.LIZJ;
            feedMultiBridgePresenter.LIZJ = null;
            feedMultiBridgePresenter.LIZIZ = false;
            if (feedMultiBridgePresenter.LIZ.LJ != null && feedMultiBridgePresenter.LIZLLL) {
                feedMultiBridgePresenter.LJ.clear();
                feedMultiBridgePresenter.LIZLLL = false;
            }
            feedMultiBridgePresenter.LIZ.LJFF.removeObserver(feedMultiBridgePresenter.LJFF);
            Disposable disposable = c21028117Am.LJIJ;
            if (disposable != null) {
                disposable.dispose();
            }
            c21028117Am.LJIIIIZZ();
            C17BR c17br2 = feedMultiWidget.e;
            C17B1 c17b1 = c17br2.LIZLLL;
            c17b1.LIZ.LIZLLL.removeObserver(c17b1.LJIIL);
            c17b1.LIZ.LJFF.removeObserver(c17b1.LJIILIIL);
            C17BK c17bk2 = c17br2.LIZIZ;
            c17bk2.LIZ.LIZ();
            c17bk2.LIZIZ.LIZ();
            c17bk2.LIZLLL.LIZ();
            c17bk2.LIZJ.LIZ();
            feedMultiWidget.LJ();
            C171Z c171z = feedMultiWidget.j;
            if (c171z != null) {
                c171z.g.clear();
                c171z.i.j = null;
                c171z.j.i = null;
            }
            feedMultiWidget.j = null;
            feedMultiWidget.h.q = null;
            feedMultiWidget.o = null;
            InterfaceC21036817Dv interfaceC21036817Dv = feedMultiWidget.c;
            if (interfaceC21036817Dv != null && (playerEvent = interfaceC21036817Dv.getPlayerEvent()) != null) {
                playerEvent.removeObserver(feedMultiWidget.q);
            }
        }
        this.l.LIZ();
        InterfaceC654510Pf4 interfaceC654510Pf4 = this.f4413m;
        if (interfaceC654510Pf4 != null) {
            interfaceC654510Pf4.reset();
        }
    }

    @Override // X.C17M1
    public final void LIZLLL(C17M3 caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
    }

    @Override // X.C17M1
    public final void LJJJJI(List<? extends InterfaceC1638720sdX> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
    }

    @Override // X.C17M1
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
    }

    @Override // X.C17M1
    public final void LJFF(C17M4 hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        C21031517Bu c21031517Bu = this.b;
        c21031517Bu.LJ = new C17D9(hub);
        c21031517Bu.LJFF.postValue(Unit.INSTANCE);
    }

    @Override // X.C17M1
    public final void LJJIJLIJ(String str) {
        AbsLivePlayerView absLivePlayerViewLIZLLL;
        C21028617Ar c21028617Ar = this.e;
        if (c21028617Ar != null && str != null && (absLivePlayerViewLIZLLL = c21028617Ar.LIZLLL()) != null) {
            ((C17DQ) c21028617Ar.LIZJ.getValue()).LIZJ(new C17CO(MultiPlayerScene.PREVIEW_FEED_FULL_SCREEN, absLivePlayerViewLIZLLL, str));
        }
    }

    @Override // X.C17M1
    public void setJsBridgeMap(Map<String, ? extends BaseStatefulMethod.Provider> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        FeedMultiWidget feedMultiWidget = this.f;
        if (feedMultiWidget != null) {
            feedMultiWidget.l.putAll(map);
            C171Z c171z = feedMultiWidget.j;
            if (c171z != null) {
                HashMap<String, BaseStatefulMethod.Provider> map2 = feedMultiWidget.l;
                Intrinsics.checkNotNullParameter(map2, "map");
                c171z.g.putAll(map2);
            }
        }
    }

    @Override // X.C17M1
    public final void LIZJ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        C21031517Bu c21031517Bu = this.b;
        c21031517Bu.LIZJ = room;
        c21031517Bu.LIZLLL.setValue(Unit.INSTANCE);
        InterfaceC654510Pf4 interfaceC654510Pf4 = this.f4413m;
        if (interfaceC654510Pf4 != null) {
            interfaceC654510Pf4.updateRoom(room);
        }
        FeedMultiWidget feedMultiWidget = this.f;
        if (feedMultiWidget != null) {
            feedMultiWidget.o = room;
            MultiDynamicManager multiDynamicManager = feedMultiWidget.k;
            if (multiDynamicManager != null) {
                multiDynamicManager.p = room;
                multiDynamicManager.LJIILJJIL();
            }
            C21028117Am c21028117Am = feedMultiWidget.g;
            c21028117Am.getClass();
            c21028117Am.LJIJJLI = room;
            feedMultiWidget.h.l = room;
            C17AV c17av = feedMultiWidget.i;
            if (c17av != null) {
                c17av.LJFF = room;
                c17av.LIZLLL();
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.f.RevMultiAnchorFeedView", "com_bytedance_android_live_revlink_impl_multianchor_feed_RevMultiAnchorFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C17M1
    public void setLivePlayerView(Object obj) {
        IRenderView iRenderView;
        C21028617Ar c21028617Ar = this.e;
        if (c21028617Ar != null) {
            if (obj instanceof IRenderView) {
                iRenderView = (IRenderView) obj;
            } else {
                iRenderView = null;
            }
            c21028617Ar.LIZLLL = iRenderView;
            InterfaceC21036817Dv interfaceC21036817Dv = c21028617Ar.LIZIZ;
            if (interfaceC21036817Dv != null && !interfaceC21036817Dv.getInnerMovePlayer()) {
                AnonymousClass1703 anonymousClass1703 = AnonymousClass1703.LIZ;
                anonymousClass1703.getClass();
                if (((Boolean) AnonymousClass1703.LJIIL.getValue(anonymousClass1703, AnonymousClass1703.LIZIZ[10])).booleanValue()) {
                    return;
                }
            }
            c21028617Ar.LIZ();
        }
    }

    @Override // X.C17M1
    public final void LJJJJL(Map<String, ? extends InterfaceC21057717Lw> map) {
        InterfaceC21033517Co interfaceC21033517Co;
        Intrinsics.checkNotNullParameter(map, "map");
        FeedMultiWidget feedMultiWidget = this.f;
        if (feedMultiWidget != null) {
            C17BR c17br = feedMultiWidget.e;
            c17br.getClass();
            InterfaceC21057717Lw interfaceC21057717Lw = (InterfaceC21057717Lw) ((HashMap) map).get("FeedMultiLinkTimeCacheUnit");
            if (interfaceC21057717Lw != null) {
                C17B1 c17b1 = c17br.LIZLLL;
                c17b1.getClass();
                if ((interfaceC21057717Lw instanceof C20936816pf) && (c17b1.LIZIZ.getState() instanceof C21034817Db) && c17b1.LJIIJ == null) {
                    Long l = ((C20936816pf) interfaceC21057717Lw).LIZ;
                    c17b1.LJIIJ = l;
                    if (l != null && (interfaceC21033517Co = c17b1.LJIIJJI) != null) {
                        interfaceC21033517Co.LJ(l.longValue());
                    }
                }
            }
        }
    }

    @Override // X.C17M1
    public final void LJIILJJIL(String str) throws JSONException {
        C0ZN8 c0zn8LIZ;
        int i;
        boolean z;
        C171D c171d = this.c;
        c171d.getClass();
        if (str != null) {
            C20951916s6 c20951916s6 = C20951916s6.LIZ;
            c20951916s6.getClass();
            if (((Boolean) C20951916s6.LJIJJ.getValue(c20951916s6, C20951916s6.LIZIZ[18])).booleanValue()) {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    int length = str.length() - 1;
                    int i2 = 0;
                    boolean z2 = false;
                    while (i2 <= length) {
                        if (!z2) {
                            i = i2;
                        } else {
                            i = length;
                        }
                        if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z2) {
                            if (!z) {
                                z2 = true;
                            } else {
                                i2++;
                            }
                        } else if (!z) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    String string = str.subSequence(i2, length + 1).toString();
                    if ((!StringsKt__StringsJVMKt.startsWith$default(string, "{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(string, "}", false, 2, null)) && (!StringsKt__StringsJVMKt.startsWith$default(string, "[", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(string, "]", false, 2, null))) {
                        return;
                    }
                } else {
                    return;
                }
            }
            JSONObject jSONObjectLIZ = C283990Axu.LIZ(str);
            if (jSONObjectLIZ.has("info") && jSONObjectLIZ.has("source") && Intrinsics.areEqual(jSONObjectLIZ.optString("source"), "zego")) {
                Object obj = jSONObjectLIZ.get("info");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                jSONObjectLIZ = (JSONObject) obj;
            }
            if (jSONObjectLIZ.has("live_crop") && (c0zn8LIZ = C0ZN9.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObjectLIZ, "live_crop"))) != null && c0zn8LIZ.LJI()) {
                c171d.LIZ = c0zn8LIZ;
            }
            if (jSONObjectLIZ.has("app_data")) {
                String string2 = JSONObjectProtectorUtils.getString(jSONObjectLIZ, "app_data");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                JSONObject jSONObject = new JSONObject(new Regex("\\\\").replace(string2, ""));
                if (jSONObject.has(MicroConstants.Key.VERSION) && jSONObject.optInt(MicroConstants.Key.VERSION) == 6) {
                    c171d.LIZIZ = C21041817Ft.LIZ(jSONObject);
                    c171d.LIZJ = str;
                    LJI(this.c);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x053a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C171D r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028417Ap.LJI(X.171D):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C21028417Ap(android.content.Context r8, int r9, X.InterfaceC21036817Dv r10) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.<init>(r8)
            r7.a = r10
            X.17Bu r3 = new X.17Bu
            r3.<init>(r8, r7)
            r7.b = r3
            X.171D r0 = new X.171D
            r0.<init>()
            r7.c = r0
            X.1764 r2 = new X.1764
            r2.<init>()
            r7.l = r2
            java.lang.Class<X.16jI> r0 = X.InterfaceC20897316jI.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.16jI r0 = (X.InterfaceC20897316jI) r0
            boolean r4 = r0.KP(r9)
            X.1703 r6 = X.AnonymousClass1703.LIZ
            r6.getClass()
            kotlin.properties.ReadOnlyProperty r5 = X.AnonymousClass1703.LJIIIIZZ
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.AnonymousClass1703.LIZIZ
            r0 = 6
            r0 = r1[r0]
            java.lang.Object r0 = r5.getValue(r6, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5e
            java.lang.Class<X.16yZ> r0 = X.InterfaceC20992016yZ.class
            X.0P7M r5 = X.C658270Pl8.LIZ(r0)
            X.16yZ r5 = (X.InterfaceC20992016yZ) r5
            com.bytedance.android.live.base.abtest.ClientABTestKey<java.lang.Boolean> r1 = X.InterfaceC1456830nuA.LIZ
            java.lang.String r0 = "LIVE_FEED_REV_MULTI_VIEW_ENABLE"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = r5.getClientABValue(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6c
        L5e:
            java.lang.Class<X.16jI> r0 = X.InterfaceC20897316jI.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.16jI r0 = (X.InterfaceC20897316jI) r0
            boolean r0 = r0.SA(r9)
            if (r0 != 0) goto L7a
        L6c:
            if (r4 == 0) goto L8f
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            if (r0 != 0) goto L8f
            boolean r0 = com.bytedance.android.live.core.utils.screen.FoldScreenUtils.LJFF()
            if (r0 != 0) goto L8f
        L7a:
            X.17Av r1 = new X.17Av
            r1.<init>(r3, r7, r4, r10)
            r7.d = r1
            X.17Ar r0 = new X.17Ar
            r0.<init>(r1, r10)
            r7.e = r0
            com.bytedance.android.live.revlink.impl.multianchor.feed.widget.FeedMultiWidget r0 = new com.bytedance.android.live.revlink.impl.multianchor.feed.widget.FeedMultiWidget
            r0.<init>(r3, r1, r4, r10)
            r7.f = r0
        L8f:
            X.17Ar r1 = r7.e
            if (r1 == 0) goto L96
            r0 = 1
            r1.LJ = r0
        L96:
            com.bytedance.android.live.revlink.impl.multianchor.feed.widget.FeedMultiWidget r0 = r7.f
            if (r0 == 0) goto L9c
            r0.d = r2
        L9c:
            com.bytedance.android.live.revlink.impl.multianchor.feed.widget.FeedMultiWidget r0 = r7.f
            if (r0 == 0) goto La3
            r0.LJFF()
        La3:
            X.17BY r0 = new X.17BY
            r0.<init>()
            r2.LIZJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028417Ap.<init>(android.content.Context, int, X.17Dv):void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws JSONException {
        Integer num;
        Integer num2;
        Integer num3;
        super.onLayout(z, i, i2, i3, i4);
        Integer num4 = this.h;
        if (num4 == null || num4.intValue() != i || (num = this.j) == null || num.intValue() != i3 || (num2 = this.i) == null || num2.intValue() != i2 || (num3 = this.k) == null || num3.intValue() != i4) {
            LJI(this.c);
            this.h = Integer.valueOf(i);
            this.j = Integer.valueOf(i3);
            this.i = Integer.valueOf(i2);
            this.k = Integer.valueOf(i4);
        }
    }
}
