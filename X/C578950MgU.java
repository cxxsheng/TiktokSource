package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.plog.AIPlogStreamViewHolder;
import com.ss.android.ugc.aweme.im.format.viewholder.FormatAvatarGuideMsgViewHolder;
import com.ss.android.ugc.aweme.im.format.viewholder.FormatPhotoViewHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C578950MgU {
    public static final Map<Class<?>, Pair<Integer, Integer>> LIZ;
    public static final Map<Integer, String> LIZIZ;
    public static final Map<Integer, AbstractC578430Mfe<?>> LIZJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZIZ = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LIZJ = linkedHashMap3;
        int i = C795202wt.LIZ + 2;
        C795202wt.LIZ = i;
        int i2 = i + 1;
        linkedHashMap.put(C579170Mgq.class, new Pair(Integer.valueOf(i), Integer.valueOf(i2)));
        Integer numValueOf = Integer.valueOf(i);
        AbstractC1704780uM5<FormatAvatarGuideMsgViewHolder> abstractC1704780uM5 = new AbstractC1704780uM5<FormatAvatarGuideMsgViewHolder>() { // from class: X.0MgV
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1218;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(775);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FormatAvatarGuideMsgViewHolder(itemView);
            }
        };
        abstractC1704780uM5.LIZ = true;
        linkedHashMap3.put(numValueOf, abstractC1704780uM5);
        Integer numValueOf2 = Integer.valueOf(i2);
        AbstractC1704780uM5<FormatAvatarGuideMsgViewHolder> abstractC1704780uM52 = new AbstractC1704780uM5<FormatAvatarGuideMsgViewHolder>() { // from class: X.0MgV
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1218;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(775);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FormatAvatarGuideMsgViewHolder(itemView);
            }
        };
        abstractC1704780uM52.LIZ = false;
        linkedHashMap3.put(numValueOf2, abstractC1704780uM52);
        linkedHashMap2.put(Integer.valueOf(i), "FormatAvatarGuideMsgData");
        linkedHashMap2.put(Integer.valueOf(i2), "FormatAvatarGuideMsgData");
        int i3 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i3;
        int i4 = i3 + 1;
        linkedHashMap.put(C0MWL.class, new Pair(Integer.valueOf(i3), Integer.valueOf(i4)));
        Integer numValueOf3 = Integer.valueOf(i3);
        AbstractC1704780uM5<C1707530uQW> abstractC1704780uM53 = new AbstractC1704780uM5<C1707530uQW>() { // from class: X.0MgW
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1220;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1707530uQW(itemView);
            }
        };
        abstractC1704780uM53.LIZ = true;
        linkedHashMap3.put(numValueOf3, abstractC1704780uM53);
        Integer numValueOf4 = Integer.valueOf(i4);
        AbstractC1704780uM5<C1707530uQW> abstractC1704780uM54 = new AbstractC1704780uM5<C1707530uQW>() { // from class: X.0MgW
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1220;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1707530uQW(itemView);
            }
        };
        abstractC1704780uM54.LIZ = false;
        linkedHashMap3.put(numValueOf4, abstractC1704780uM54);
        linkedHashMap2.put(Integer.valueOf(i3), "FormatCardData");
        linkedHashMap2.put(Integer.valueOf(i4), "FormatCardData");
        int i5 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i5;
        int i6 = i5 + 1;
        linkedHashMap.put(C0MKN.class, new Pair(Integer.valueOf(i5), Integer.valueOf(i6)));
        Integer numValueOf5 = Integer.valueOf(i5);
        AbstractC1704780uM5<FormatPhotoViewHolder> abstractC1704780uM55 = new AbstractC1704780uM5<FormatPhotoViewHolder>() { // from class: X.0MgX
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1994;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FormatPhotoViewHolder(itemView);
            }
        };
        abstractC1704780uM55.LIZ = true;
        linkedHashMap3.put(numValueOf5, abstractC1704780uM55);
        Integer numValueOf6 = Integer.valueOf(i6);
        AbstractC1704780uM5<FormatPhotoViewHolder> abstractC1704780uM56 = new AbstractC1704780uM5<FormatPhotoViewHolder>() { // from class: X.0MgX
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1994;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FormatPhotoViewHolder(itemView);
            }
        };
        abstractC1704780uM56.LIZ = false;
        linkedHashMap3.put(numValueOf6, abstractC1704780uM56);
        linkedHashMap2.put(Integer.valueOf(i5), "FormatStoryPictureData");
        linkedHashMap2.put(Integer.valueOf(i6), "FormatStoryPictureData");
        int i7 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i7;
        int i8 = i7 + 1;
        linkedHashMap.put(C575180MaP.class, new Pair(Integer.valueOf(i7), Integer.valueOf(i8)));
        Integer numValueOf7 = Integer.valueOf(i7);
        AbstractC1704780uM5<AIPlogStreamViewHolder> abstractC1704780uM57 = new AbstractC1704780uM5<AIPlogStreamViewHolder>() { // from class: X.0MgM
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1980;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AIPlogStreamViewHolder(itemView);
            }
        };
        abstractC1704780uM57.LIZ = true;
        linkedHashMap3.put(numValueOf7, abstractC1704780uM57);
        Integer numValueOf8 = Integer.valueOf(i8);
        AbstractC1704780uM5<AIPlogStreamViewHolder> abstractC1704780uM58 = new AbstractC1704780uM5<AIPlogStreamViewHolder>() { // from class: X.0MgM
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1980;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AIPlogStreamViewHolder(itemView);
            }
        };
        abstractC1704780uM58.LIZ = false;
        linkedHashMap3.put(numValueOf8, abstractC1704780uM58);
        linkedHashMap2.put(Integer.valueOf(i7), "FormatPlogStreamData");
        linkedHashMap2.put(Integer.valueOf(i8), "FormatPlogStreamData");
        int i9 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i9;
        int i10 = i9 + 1;
        linkedHashMap.put(C0MWM.class, new Pair(Integer.valueOf(i9), Integer.valueOf(i10)));
        Integer numValueOf9 = Integer.valueOf(i9);
        AbstractC1704780uM5<C1707640uQh> abstractC1704780uM59 = new AbstractC1704780uM5<C1707640uQh>() { // from class: X.0MgY
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1707640uQh(itemView);
            }
        };
        abstractC1704780uM59.LIZ = true;
        linkedHashMap3.put(numValueOf9, abstractC1704780uM59);
        Integer numValueOf10 = Integer.valueOf(i10);
        AbstractC1704780uM5<C1707640uQh> abstractC1704780uM510 = new AbstractC1704780uM5<C1707640uQh>() { // from class: X.0MgY
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1707640uQh(itemView);
            }
        };
        abstractC1704780uM510.LIZ = false;
        linkedHashMap3.put(numValueOf10, abstractC1704780uM510);
        linkedHashMap2.put(Integer.valueOf(i9), "FormatStreamTextOnlyData");
        linkedHashMap2.put(Integer.valueOf(i10), "FormatStreamTextOnlyData");
    }
}
