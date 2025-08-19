package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.log.LiveFragmentTracer;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter;
import com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.0Ams, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C277150Ams extends LiveFragmentStatePagerAdapter implements InterfaceC277210Amy {
    public final ArrayList<InterfaceC277180Amv> d;
    public final InterfaceC272740Afl e;
    public final C274700Aiv f;
    public final RenamedArrayMap g;
    public final String h;

    public InterfaceC275220Ajl LJJI() {
        return new LivePlayFragment();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.e.size();
    }

    public final String LJJIFFI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.h);
        sb.append("_LDPA-");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter
    public final String LJJ(int i) {
        return LJJIII(this.e.LJIIJJI(i));
    }

    public final InterfaceC275220Ajl LJJII(int i) {
        return (InterfaceC275220Ajl) this.g.get(LJJ(i));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        int iLJIIIZ = this.e.LJIIIZ(((Fragment) obj).getArguments());
        if (iLJIIIZ < 0) {
            return -2;
        }
        return iLJIIIZ;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter
    public final String getItemStreamData(int i) {
        if (i >= 0 && i < this.e.size()) {
            return LiveBundleOptUtils.getStringBinderData(this.e.LJIIJJI(i), "live.intent.extra.PULL_STREAM_DATA");
        }
        return null;
    }

    public static String LJJIII(Bundle bundle) {
        String string = bundle.getString("live.intent.extra.item_id_for_view_pager", "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        long j = bundle.getLong("live.intent.extra.ROOM_ID", -1L);
        boolean z = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
        String strValueOf = String.valueOf(j);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf);
            sb.append("_pseudo");
            strValueOf = StringBuilderCache.release(sb);
        }
        bundle.putString("live.intent.extra.item_id_for_view_pager", strValueOf);
        return strValueOf;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.b;
        if (fragmentTransaction != null) {
            try {
                try {
                    fragmentTransaction.commitNowAllowingStateLoss();
                    this.a.executePendingTransactions();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ada.liv586", "fin1u", "java/lang/Exception", ProfileManager.VERSION);
                    String strLJJIFFI = LJJIFFI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fragment transaction error ");
                    sb.append(Log.getStackTraceString(e));
                    LiveFeedMainMonitor.LIZ("inder_draw", "finishUpdate", "", strLJJIFFI, StringBuilderCache.release(sb));
                }
            } finally {
                this.b = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0199  */
    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment getItem(int r12) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C277150Ams.getItem(int):androidx.fragment.app.Fragment");
    }

    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Bundle bundleLJIIJJI;
        IMiddlewareLiveRoomPlayFragment iMiddlewareLiveRoomPlayFragment = (IMiddlewareLiveRoomPlayFragment) super.instantiateItem(viewGroup, i);
        String strLJJ = LJJ(i);
        this.g.put(strLJJ, iMiddlewareLiveRoomPlayFragment);
        Bundle arguments = iMiddlewareLiveRoomPlayFragment.getFragment().getArguments();
        if (arguments != null) {
            arguments.putBoolean("is_follow_cover", this.e instanceof C279570Aqm);
            String string = "";
            if (i >= 0 && i <= this.e.size() && !TextUtils.isEmpty(strLJJ) && (bundleLJIIJJI = this.e.LJIIJJI(i)) != null && strLJJ.equals(LJJIII(bundleLJIIJJI))) {
                string = bundleLJIIJJI.getString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", "");
            }
            if (!TextUtils.isEmpty(string)) {
                arguments.putString("live.intent.extra.EXTRA_PICO_ROOM_BG_INFO", string);
            }
        }
        Iterator<InterfaceC277180Amv> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, viewGroup);
        }
        String strLJJIFFI = LJJIFFI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position=");
        sb.append(i);
        sb.append(",total=");
        sb.append(this.g.size());
        sb.append(" fragment=");
        sb.append(iMiddlewareLiveRoomPlayFragment.getFragment().hashCode());
        LiveFeedMainMonitor.printFeedLog("inder_draw", "instantiateItem", strLJJ, "", strLJJIFFI, StringBuilderCache.release(sb));
        return iMiddlewareLiveRoomPlayFragment;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj instanceof InterfaceC275220Ajl) {
            InterfaceC275220Ajl interfaceC275220Ajl = (InterfaceC275220Ajl) obj;
            LiveFragmentTracer.LJII(i, interfaceC275220Ajl.getFragment());
            interfaceC275220Ajl.stopRoom("finalCleanUp");
            this.g.remove(LJJIII(interfaceC275220Ajl.getFragment().getArguments()));
            String strLJJIFFI = LJJIFFI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("position=");
            sb.append(i);
            sb.append(", total=");
            sb.append(this.g.size());
            sb.append(" fragment=");
            sb.append(interfaceC275220Ajl.getFragment().hashCode());
            LiveFeedMainMonitor.printFeedLog("inder_draw", "destroyItem", "", "", strLJJIFFI, StringBuilderCache.release(sb));
        }
        super.destroyItem(viewGroup, i, obj);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Aiv, java.lang.Object] */
    public C277150Ams(FragmentManager fragmentManager, AbstractC272200Aet abstractC272200Aet, InterfaceC272670Afe interfaceC272670Afe, String str) {
        super(fragmentManager);
        this.d = new ArrayList<>();
        ?? r1 = new InterfaceC273640AhD() { // from class: X.0Aiv
            @Override // X.InterfaceC273640AhD
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC273640AhD
            public final void onChange() {
                this.LIZ.notifyDataSetChanged();
            }
        };
        this.f = r1;
        this.g = new RenamedArrayMap();
        this.h = "";
        this.e = abstractC272200Aet;
        ((HashSet) abstractC272200Aet.a).add(r1);
        this.h = str;
    }
}
