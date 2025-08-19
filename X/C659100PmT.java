package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS52S0100000_15;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.ktv.common.model.api.MidiSkinList;
import com.bytedance.android.live.ktv.common.model.api.TagList;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.skin.viewHolder.KtvHonorTagViewBinder;
import com.bytedance.android.livesdk.ktvimpl.base.skin.viewHolder.KtvMidiSkinViewBinder;
import com.bytedance.android.livesdkapi.depend.message.GetDressPageListMode;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressPageItem;
import com.bytedance.android.livesdkapi.depend.message.TagDressPageItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0PmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659100PmT extends LiveRecyclableWidget {
    public final InterfaceC659110PmU a;
    public RecyclerView b;
    public final C849740XEz c = new C849740XEz();
    public TextView d;
    public View e;
    public View f;
    public TextView g;
    public ImageView h;
    public int i;
    public View j;
    public RecyclerView k;
    public final C849740XEz l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f1974m;
    public View n;
    public TextView o;
    public ImageView p;
    public int q;
    public final C659040PmN r;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3d92;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ALogger.i("KtvDressWidget", "onUnload");
    }

    public C659100PmT(InterfaceC659110PmU interfaceC659110PmU) {
        this.a = interfaceC659110PmU;
        GetDressPageListMode getDressPageListMode = GetDressPageListMode.LIST_MODE_PREVIEW;
        this.i = getDressPageListMode.getValue();
        this.l = new C849740XEz();
        this.q = getDressPageListMode.getValue();
        this.r = new C659040PmN();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ALogger.i("KtvDressWidget", "onInit");
        if (this.containerView != null) {
            this.b = (RecyclerView) findViewById(R.id.n1__res_0x7f0a5de7);
            this.d = (TextView) findViewById(R.id.n1x);
            this.e = findViewById(R.id.n19);
            this.f = findViewById(R.id.n16);
            this.g = (TextView) findViewById(R.id.n18);
            this.h = (ImageView) findViewById(R.id.n17);
            View view = this.e;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 443));
            }
            View view2 = this.f;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS52S0100000_15(this, 35));
            }
            KtvContext.L1.getClass();
            if (C0PWP.LJIIIZ()) {
                View viewFindViewById = findViewById(R.id.n1y);
                this.j = viewFindViewById;
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                this.k = (RecyclerView) findViewById(R.id.n13);
                this.f1974m = (TextView) findViewById(R.id.n1z);
                this.n = findViewById(R.id.n10);
                this.o = (TextView) findViewById(R.id.n12);
                this.p = (ImageView) findViewById(R.id.n11);
                View view3 = this.n;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS52S0100000_15(this, 36));
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        TagList tagListPV0;
        ALogger.i("KtvDressWidget", "onLoad");
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new SSLinearLayoutManager(this.context, 0));
        }
        this.c.LLLLJI(C659080PmR.class, new KtvHonorTagViewBinder(this.a, this.r));
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.c);
        }
        RecyclerView recyclerView3 = this.k;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new SSLinearLayoutManager(this.context, 0));
        }
        this.l.LLLLJI(C659090PmS.class, new KtvMidiSkinViewBinder(this.a, this.r));
        RecyclerView recyclerView4 = this.k;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(this.l);
        }
        InterfaceC659110PmU interfaceC659110PmU = this.a;
        if (interfaceC659110PmU != null) {
            interfaceC659110PmU.cw(this, new AObjectS153S0100000_15(this, 215));
        }
        InterfaceC659110PmU interfaceC659110PmU2 = this.a;
        MidiSkinList midiSkinListA31 = null;
        if (interfaceC659110PmU2 != null) {
            tagListPV0 = interfaceC659110PmU2.PV0();
        } else {
            tagListPV0 = null;
        }
        GetDressPageListMode getDressPageListMode = GetDressPageListMode.LIST_MODE_PREVIEW;
        Ig(tagListPV0, getDressPageListMode.getValue());
        InterfaceC659110PmU interfaceC659110PmU3 = this.a;
        if (interfaceC659110PmU3 != null) {
            interfaceC659110PmU3.y10(this, new AObjectS153S0100000_15(this, 216));
        }
        InterfaceC659110PmU interfaceC659110PmU4 = this.a;
        if (interfaceC659110PmU4 != null) {
            midiSkinListA31 = interfaceC659110PmU4.a31();
        }
        Jg(midiSkinListA31, getDressPageListMode.getValue());
        InterfaceC659110PmU interfaceC659110PmU5 = this.a;
        if (interfaceC659110PmU5 != null) {
            interfaceC659110PmU5.hT(this, new AObjectS145S0100000_5(this, 29));
        }
    }

    public final void Ig(TagList tagList, int i) {
        Integer numValueOf;
        List<TagDressPageItem> tags;
        RecyclerView.LayoutManager sSLinearLayoutManager;
        List<TagDressPageItem> tags2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleHonorTagChangeList， tag size: ");
        if (tagList != null && (tags2 = tagList.getTags()) != null) {
            numValueOf = Integer.valueOf(tags2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("KtvDressWidget", StringBuilderCache.release(sb));
        int i2 = 0;
        if (tagList != null && (tags = tagList.getTags()) != null && !tags.isEmpty()) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                if (i == GetDressPageListMode.LIST_MODE_FULL.getValue()) {
                    sSLinearLayoutManager = new SSGridLayoutManager(this.context, 4, 1);
                } else {
                    sSLinearLayoutManager = new SSLinearLayoutManager(this.context, 0);
                }
                recyclerView.setLayoutManager(sSLinearLayoutManager);
            }
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view = this.f;
            if (view != null) {
                List<TagDressPageItem> tags3 = tagList.getTags();
                if (tags3 == null || tags3.size() < 4) {
                    i2 = 8;
                }
                view.setVisibility(i2);
            }
            if (i == GetDressPageListMode.LIST_MODE_FULL.getValue()) {
                TextView textView2 = this.g;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e2e));
                }
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f086dd7);
                }
            } else {
                TextView textView3 = this.g;
                if (textView3 != null) {
                    textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e2f));
                }
                ImageView imageView2 = this.h;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f086dd6);
                }
            }
            this.i = i;
            ArrayList arrayList = new ArrayList();
            List<TagDressPageItem> tags4 = tagList.getTags();
            if (tags4 != null) {
                Iterator<T> it = tags4.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C659080PmR(tagList.getAvatar(), (TagDressPageItem) it.next(), i));
                }
            }
            C849740XEz c849740XEz = this.c;
            c849740XEz.a = arrayList;
            c849740XEz.notifyDataSetChanged();
            return;
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
    }

    public final void Jg(MidiSkinList midiSkinList, int i) {
        Integer numValueOf;
        List<MidiSkinDressPageItem> midiSkins;
        RecyclerView.LayoutManager sSLinearLayoutManager;
        List<MidiSkinDressPageItem> midiSkins2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMidiSkinChangeList， midiSkinList size: ");
        if (midiSkinList != null && (midiSkins2 = midiSkinList.getMidiSkins()) != null) {
            numValueOf = Integer.valueOf(midiSkins2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("KtvDressWidget", StringBuilderCache.release(sb));
        int i2 = 0;
        if (midiSkinList != null && (midiSkins = midiSkinList.getMidiSkins()) != null && !midiSkins.isEmpty()) {
            RecyclerView recyclerView = this.k;
            if (recyclerView != null) {
                if (i == GetDressPageListMode.LIST_MODE_FULL.getValue()) {
                    sSLinearLayoutManager = new SSGridLayoutManager(this.context, 2, 1);
                } else {
                    sSLinearLayoutManager = new SSLinearLayoutManager(this.context, 0);
                }
                recyclerView.setLayoutManager(sSLinearLayoutManager);
            }
            TextView textView = this.f1974m;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view = this.n;
            if (view != null) {
                List<MidiSkinDressPageItem> midiSkins3 = midiSkinList.getMidiSkins();
                if (midiSkins3 == null || midiSkins3.size() < 2) {
                    i2 = 8;
                }
                view.setVisibility(i2);
            }
            if (i == GetDressPageListMode.LIST_MODE_FULL.getValue()) {
                TextView textView2 = this.o;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e2e));
                }
                ImageView imageView = this.p;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f086dd7);
                }
            } else {
                TextView textView3 = this.o;
                if (textView3 != null) {
                    textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e2f));
                }
                ImageView imageView2 = this.p;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f086dd6);
                }
            }
            this.q = i;
            ArrayList arrayList = new ArrayList();
            List<MidiSkinDressPageItem> midiSkins4 = midiSkinList.getMidiSkins();
            if (midiSkins4 != null) {
                Iterator<T> it = midiSkins4.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C659090PmS((MidiSkinDressPageItem) it.next(), i));
                }
            }
            C849740XEz c849740XEz = this.l;
            c849740XEz.a = arrayList;
            c849740XEz.notifyDataSetChanged();
            return;
        }
        TextView textView4 = this.f1974m;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
    }
}
