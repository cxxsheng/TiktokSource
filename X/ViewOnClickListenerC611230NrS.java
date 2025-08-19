package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.RitTagUI;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.internal.FlowLayout;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class ViewOnClickListenerC611230NrS extends AbstractC609120No3<WindowV2ProductItemVO> implements View.OnClickListener, InterfaceC611650Ns8 {
    public final C611530Nrw g;
    public final C611540Nrx h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C611770NsK c611770NsK;
        ViewGroup viewGroup;
        super.onUnBind();
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y7y);
        if (viewGroup2 != null) {
            List<View> children = ViewKt.getChildren(viewGroup2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            for (View view : children) {
                if ((view instanceof C611770NsK) && (c611770NsK = (C611770NsK) view) != null) {
                    View tagView = c611770NsK.getTagView();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c611770NsK);
                    if (tagView instanceof C1045603wB) {
                        ViewGroup group = (ViewGroup) tagView;
                        if (WindowConstDef.LJIJI) {
                            C611530Nrw c611530Nrw = this.g;
                            c611530Nrw.getClass();
                            Intrinsics.checkNotNullParameter(group, "group");
                            if (c611530Nrw.a.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                                ViewParent parent = group.getParent();
                                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, group);
                                }
                                for (View view2 : ViewKt.getChildren(group)) {
                                    RitTagUI.RitTagUIItem.UIItemType uIItemType = C611530Nrw.e.get(view2.getClass());
                                    if (uIItemType != null && (view2 instanceof InterfaceC611630Ns6)) {
                                        LinkedBlockingQueue<InterfaceC611630Ns6> linkedBlockingQueue = c611530Nrw.b.get(uIItemType);
                                        if (linkedBlockingQueue == null) {
                                            linkedBlockingQueue = new LinkedBlockingQueue<>();
                                            c611530Nrw.b.put(uIItemType, linkedBlockingQueue);
                                        }
                                        linkedBlockingQueue.add(view2);
                                    }
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(group);
                                c611530Nrw.c.add(group);
                            }
                        }
                    } else {
                        C612570Ntc c612570NtcLJFF = this.a.LJFF();
                        if (c612570NtcLJFF != null) {
                            Class<?> cls = tagView.getClass();
                            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<android.view.View>");
                            c612570NtcLJFF.LIZJ(tagView, cls);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC611230NrS(Fragment fragment) {
        C611530Nrw c611530Nrw;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        synchronized (C611530Nrw.d) {
            ConcurrentHashMap<LifecycleOwner, C611530Nrw> concurrentHashMap = C611530Nrw.f;
            c611530Nrw = concurrentHashMap.get(fragment);
            if (c611530Nrw == null) {
                c611530Nrw = new C611530Nrw(fragment);
                concurrentHashMap.put(fragment, c611530Nrw);
                fragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0Nrv
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            C611530Nrw.f.remove(source);
                        }
                    }
                });
            }
        }
        this.g = c611530Nrw;
        RenamedLruCache<Integer, C611540Nrx> renamedLruCache = C611540Nrx.LJ;
        C611540Nrx c611540Nrx = renamedLruCache.get(917514);
        if (c611540Nrx == null) {
            c611540Nrx = new C611540Nrx();
            renamedLruCache.put(917514, c611540Nrx);
        }
        this.h = c611540Nrx;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x014e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x006b A[SYNTHETIC] */
    @Override // X.AbstractC609120No3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJL(final com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r28) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC611230NrS.LLJJL(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO):void");
    }

    @Override // X.InterfaceC611650Ns8
    public final boolean LJIL(View view, FlowLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (view != null && (view instanceof C611770NsK)) {
            C611770NsK c611770NsK = (C611770NsK) view;
            if (c611770NsK.getChildCount() != 0) {
                this.b.LIZ(c611770NsK.getTagView());
                return true;
            }
        }
        return false;
    }

    public void LLJLIL(C08O3 couponView, C611250NrU item) {
        Intrinsics.checkNotNullParameter(couponView, "couponView");
        Intrinsics.checkNotNullParameter(item, "item");
        C08O3.LIZ(couponView, item.LIZIZ, item.LIZ, C337620D5h.LIZJ(item.LJFF), false, 48);
        couponView.setTextColor(item.LIZJ);
        String str = item.LJI;
        if (str != null && C337620D5h.LIZJ(str)) {
            try {
                couponView.setPrefixBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(item.LJI));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.pro14.pre.el.tag2.ECWindowProductCardSeckillInfoAndTagsElementPresenter", "dis10pos5cou1v", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        Integer num = item.LJIIIIZZ;
        if (num != null && num.intValue() == 1) {
            ImageView imageView = couponView.c;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View view = couponView.e;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        couponView.requestLayout();
    }
}
