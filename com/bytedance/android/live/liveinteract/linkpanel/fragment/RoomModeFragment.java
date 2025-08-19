package com.bytedance.android.live.liveinteract.linkpanel.fragment;

import X.C04YA;
import X.C292680BSl;
import X.ViewOnClickListenerC1274604s1;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.RoomModeFragment;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RoomModeFragment extends C04YA {
    public RecyclerView c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 97));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 98));

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/RoomModeFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RoomModeFragment";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RoomMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoomMode[] $VALUES;
        public static final RoomMode AUDIO_CHAT_ROOM;
        public static final RoomMode CHORUS;
        public static final RoomMode KTV;
        public static final RoomMode RADIO;
        public final String value;

        public static EnumEntries<RoomMode> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static RoomMode[] values() {
            return (RoomMode[]) $VALUES.clone();
        }

        static {
            RoomMode roomMode = new RoomMode("AUDIO_CHAT_ROOM", 0, "room");
            AUDIO_CHAT_ROOM = roomMode;
            RoomMode roomMode2 = new RoomMode("RADIO", 1, "radio");
            RADIO = roomMode2;
            RoomMode roomMode3 = new RoomMode("KTV", 2, "ktv");
            KTV = roomMode3;
            RoomMode roomMode4 = new RoomMode("CHORUS", 3, "chorus");
            CHORUS = roomMode4;
            RoomMode[] roomModeArr = {roomMode, roomMode2, roomMode3, roomMode4};
            $VALUES = roomModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roomModeArr);
        }

        public static RoomMode valueOf(String str) {
            return (RoomMode) Enum.valueOf(RoomMode.class, str);
        }

        public RoomMode(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static String uV(RoomMode roomMode) {
        int i = C292680BSl.LIZ[roomMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "102";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "101";
            }
            return "100";
        }
        return "103";
    }

    public static String vV(RoomMode roomMode) {
        int i = C292680BSl.LIZ[roomMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "chorus";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "KTV";
            }
            return "chatroom";
        }
        return "live";
    }

    public final class RoomModeItemViewHolder extends RecyclerView.ViewHolder {
        public RoomMode a;
        public final View b;
        public final ImageView c;
        public final TextView d;
        public final TextView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoomModeItemViewHolder(RoomModeFragment roomModeFragment, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wft);
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wgl);
            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wgm);
            this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wgk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnClickListenerC1274604s1(new ALambdaS479S0200000_6(this, roomModeFragment, 23), 500L));
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpw);
        this.c = recyclerView;
        if (recyclerView != null) {
            final List list = (List) this.e.getValue();
            recyclerView.setAdapter(new RecyclerView.Adapter<RoomModeItemViewHolder>(this, list) { // from class: X.0BSj
                public final List<C292670BSk> a;
                public final /* synthetic */ RoomModeFragment b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(list, "roomModeList");
                    this.b = this;
                    this.a = list;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d29, parent, false);
                    RoomModeFragment roomModeFragment = this.b;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new RoomModeFragment.RoomModeItemViewHolder(roomModeFragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    View view2;
                    RoomModeFragment.RoomModeItemViewHolder holder = (RoomModeFragment.RoomModeItemViewHolder) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.a = this.a.get(i).LJ;
                    ImageView imageView = holder.c;
                    if (imageView != null) {
                        imageView.setImageResource(this.a.get(i).LIZ);
                    }
                    View view3 = holder.b;
                    if (view3 != null) {
                        view3.setBackgroundResource(this.a.get(i).LIZIZ);
                    }
                    TextView textView = holder.d;
                    if (textView != null) {
                        textView.setText(this.a.get(i).LIZJ);
                    }
                    TextView textView2 = holder.e;
                    if (textView2 != null) {
                        textView2.setText(this.a.get(i).LIZLLL);
                    }
                    if (this.b.d.getValue() == holder.a && (view2 = holder.b) != null) {
                        view2.setSelected(true);
                    }
                }
            });
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new GridLayoutManager(getContext(), 2));
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TL
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    outRect.bottom = C1621630sBy.LIZJ(10.0f);
                    if (childAdapterPosition % 2 == 0) {
                        outRect.right = C1621630sBy.LIZJ(8.0f);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bcb, viewGroup, false);
    }
}
