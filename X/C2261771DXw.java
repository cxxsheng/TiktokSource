package X;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261771DXw extends AbstractC19264310Ic {
    public LongPressLayout LJII;
    public View LJIIIIZZ;
    public Aweme LJIIIZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJIIIZ = state.LIZ;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        PostLayoutType postLayoutType;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p23);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null && (postLayoutType = c1dxtLIZ.LJIIJ) != null) {
            int i = C2261761DXv.LIZ[postLayoutType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    final View view = this.LJIIIIZZ;
                    if (view != null) {
                        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.1DXx
                            @Override // androidx.core.view.AccessibilityDelegateCompat
                            public final void sendAccessibilityEvent(View host, int i2) {
                                String str;
                                C1758690vl2 c1758690vl2;
                                String strLJJL;
                                String str2;
                                C1DXL c1dxl;
                                C1DXS c1dxs;
                                Intrinsics.checkNotNullParameter(host, "host");
                                if (i2 == 1) {
                                    if (C1DY4.LIZIZ() && C1DY4.LIZ() && (c1dxs = (C1DXS) this.a.LJIIIIZZ(C1DXS.class)) != null && c1dxs.LJIIL) {
                                        c1dxs.LJJ(host);
                                        return;
                                    }
                                    return;
                                }
                                View view2 = view;
                                C2261771DXw c2261771DXw = this.a;
                                Aweme aweme = c2261771DXw.LJIIIZ;
                                String string = "";
                                if (aweme != null) {
                                    StringBuilder sb = new StringBuilder();
                                    C1DXT c1dxtLIZ2 = C1DXD.LIZ(c2261771DXw);
                                    if (c1dxtLIZ2 != null && c1dxtLIZ2.LJJIII(aweme)) {
                                        sb.append("刚刚看过,");
                                    }
                                    C10IY c10iy = (C10IY) c2261771DXw.LJIIIIZZ(C10IY.class);
                                    C1DXJ c1dxj = (C1DXJ) c2261771DXw.LJIIIIZZ(C1DXJ.class);
                                    String str3 = null;
                                    if (c1dxj != null && c1dxj.LJIILL != null && (c1dxl = (C1DXL) c2261771DXw.LJIIIIZZ(C1DXL.class)) != null) {
                                        str = c1dxl.LJIILL;
                                    } else {
                                        str = null;
                                    }
                                    if (c10iy != null) {
                                        c1758690vl2 = new C1758690vl2(c10iy.LJIIL, c10iy.LJIILIIL, str);
                                    } else {
                                        C10IX c10ix = (C10IX) c2261771DXw.LJIIIIZZ(C10IX.class);
                                        if (c10ix != null) {
                                            c1758690vl2 = new C1758690vl2(c10ix.LJIIJJI, c10ix.LJIIL, str);
                                        } else {
                                            c1758690vl2 = new C1758690vl2(null, null, null);
                                        }
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    C1DYI c1dyi = (C1DYI) c2261771DXw.LJIIIIZZ(C1DYI.class);
                                    if (c1dyi != null) {
                                        C1DY5 c1dy5 = c1dyi.LJIIIIZZ;
                                        if (c1dy5 == null || (strLJJL = c1dy5.LJJL()) == null) {
                                            strLJJL = "";
                                        }
                                    } else {
                                        strLJJL = null;
                                    }
                                    sb2.append(strLJJL);
                                    sb2.append(',');
                                    sb.append(StringBuilderCache.release(sb2));
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    if (C21629519e6.LJJJIL(aweme)) {
                                        str2 = "图文";
                                    } else {
                                        str2 = "视频";
                                    }
                                    sb3.append(str2);
                                    sb3.append(',');
                                    sb.append(StringBuilderCache.release(sb3));
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    String str4 = c1758690vl2.LIZ;
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    sb4.append(str4);
                                    sb4.append(',');
                                    sb.append(StringBuilderCache.release(sb4));
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(c1758690vl2.LIZJ);
                                    sb5.append(',');
                                    sb.append(StringBuilderCache.release(sb5));
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    String str5 = c1758690vl2.LIZIZ;
                                    if (str5 != null) {
                                        string = str5;
                                    }
                                    sb6.append(string);
                                    sb6.append(',');
                                    sb.append(StringBuilderCache.release(sb6));
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    C1DX6 c1dx6 = (C1DX6) c2261771DXw.LJIIIIZZ(C1DX6.class);
                                    if (c1dx6 != null) {
                                        str3 = c1dx6.LJIIIIZZ;
                                    }
                                    sb7.append(str3);
                                    sb7.append(',');
                                    sb.append(StringBuilderCache.release(sb7));
                                    sb.append("按钮");
                                    string = sb.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                }
                                view2.setContentDescription(string);
                                super.sendAccessibilityEvent(host, i2);
                            }
                        });
                        return;
                    }
                    return;
                }
            } else {
                final View view2 = this.LJIIIIZZ;
                if (view2 == null) {
                    return;
                }
                ViewCompat.setAccessibilityDelegate(view2, new AccessibilityDelegateCompat() { // from class: X.1DXz
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void sendAccessibilityEvent(View host, int i2) {
                        String strLJJL;
                        String str;
                        String str2;
                        String str3;
                        String str4;
                        C1DXS c1dxs;
                        Intrinsics.checkNotNullParameter(host, "host");
                        if (i2 == 1) {
                            if (C1DY4.LIZIZ() && C1DY4.LIZ() && (c1dxs = (C1DXS) this.a.LJIIIIZZ(C1DXS.class)) != null && c1dxs.LJIIL) {
                                c1dxs.LJJ(host);
                                return;
                            }
                            return;
                        }
                        View view3 = view2;
                        C2261771DXw c2261771DXw = this.a;
                        Aweme aweme = c2261771DXw.LJIIIZ;
                        String string = "";
                        if (aweme != null) {
                            StringBuilder sb = new StringBuilder();
                            C1DXT c1dxtLIZ2 = C1DXD.LIZ(c2261771DXw);
                            if (c1dxtLIZ2 != null && c1dxtLIZ2.LJJIII(aweme)) {
                                sb.append("刚刚看过,");
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            C1DYI c1dyi = (C1DYI) c2261771DXw.LJIIIIZZ(C1DYI.class);
                            String str5 = null;
                            if (c1dyi != null) {
                                C1DY5 c1dy5 = c1dyi.LJIIIIZZ;
                                if (c1dy5 == null || (strLJJL = c1dy5.LJJL()) == null) {
                                    strLJJL = "";
                                }
                            } else {
                                strLJJL = null;
                            }
                            sb2.append(strLJJL);
                            sb2.append(',');
                            sb.append(StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            if (C21629519e6.LJJJIL(aweme)) {
                                str = "图文";
                            } else {
                                str = "视频";
                            }
                            sb3.append(str);
                            sb3.append(',');
                            sb.append(StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            C10IZ c10iz = (C10IZ) c2261771DXw.LJIIIIZZ(C10IZ.class);
                            if (c10iz == null || (str2 = c10iz.LJIIJ) == null) {
                                str2 = "";
                            }
                            sb4.append(str2);
                            sb4.append(',');
                            sb.append(StringBuilderCache.release(sb4));
                            StringBuilder sb5 = StringBuilderCache.get();
                            C1DXJ c1dxj = (C1DXJ) c2261771DXw.LJIIIIZZ(C1DXJ.class);
                            if (c1dxj != null) {
                                str3 = c1dxj.LJIILL;
                            } else {
                                str3 = null;
                            }
                            sb5.append(str3);
                            sb5.append(',');
                            sb.append(StringBuilderCache.release(sb5));
                            StringBuilder sb6 = StringBuilderCache.get();
                            C10IZ c10iz2 = (C10IZ) c2261771DXw.LJIIIIZZ(C10IZ.class);
                            if (c10iz2 != null && (str4 = c10iz2.LJIIJJI) != null) {
                                string = str4;
                            }
                            sb6.append(string);
                            sb6.append(',');
                            sb.append(StringBuilderCache.release(sb6));
                            StringBuilder sb7 = StringBuilderCache.get();
                            C1DX6 c1dx6 = (C1DX6) c2261771DXw.LJIIIIZZ(C1DX6.class);
                            if (c1dx6 != null) {
                                str5 = c1dx6.LJIIIIZZ;
                            }
                            sb7.append(str5);
                            sb7.append(',');
                            sb.append(StringBuilderCache.release(sb7));
                            sb.append("按钮");
                            string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        }
                        view3.setContentDescription(string);
                        super.sendAccessibilityEvent(host, i2);
                    }
                });
                return;
            }
        }
        final LongPressLayout longPressLayout = this.LJII;
        if (longPressLayout == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(longPressLayout, new AccessibilityDelegateCompat() { // from class: X.1DXy
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void sendAccessibilityEvent(View host, int i2) {
                String str;
                String str2;
                String strLJJL;
                C1DXS c1dxs;
                Intrinsics.checkNotNullParameter(host, "host");
                if (i2 == 1) {
                    if (C1DY4.LIZIZ() && C1DY4.LIZ() && (c1dxs = (C1DXS) this.a.LJIIIIZZ(C1DXS.class)) != null && c1dxs.LJIIL) {
                        c1dxs.LJJ(host);
                        return;
                    }
                    return;
                }
                LongPressLayout longPressLayout2 = longPressLayout;
                C2261771DXw c2261771DXw = this.a;
                Aweme aweme = c2261771DXw.LJIIIZ;
                String string = "";
                if (aweme != null) {
                    StringBuilder sb = new StringBuilder();
                    C1DXT c1dxtLIZ2 = C1DXD.LIZ(c2261771DXw);
                    if (c1dxtLIZ2 != null && c1dxtLIZ2.LJJIII(aweme)) {
                        sb.append("刚刚看过,");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    C1DYI c1dyi = (C1DYI) c2261771DXw.LJIIIIZZ(C1DYI.class);
                    String str3 = null;
                    if (c1dyi != null) {
                        C1DY5 c1dy5 = c1dyi.LJIIIIZZ;
                        if (c1dy5 != null && (strLJJL = c1dy5.LJJL()) != null) {
                            string = strLJJL;
                        }
                    } else {
                        string = null;
                    }
                    sb2.append(string);
                    sb2.append(',');
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    if (C21629519e6.LJJJIL(aweme)) {
                        str = "图文";
                    } else {
                        str = "视频";
                    }
                    sb3.append(str);
                    sb3.append(',');
                    sb.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(aweme.getDesc());
                    sb4.append(',');
                    sb.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    C1DXJ c1dxj = (C1DXJ) c2261771DXw.LJIIIIZZ(C1DXJ.class);
                    if (c1dxj != null) {
                        str2 = c1dxj.LJIILL;
                    } else {
                        str2 = null;
                    }
                    sb5.append(str2);
                    sb5.append(',');
                    sb.append(StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    C1DX6 c1dx6 = (C1DX6) c2261771DXw.LJIIIIZZ(C1DX6.class);
                    if (c1dx6 != null) {
                        str3 = c1dx6.LJIIIIZZ;
                    }
                    sb6.append(str3);
                    sb6.append(',');
                    sb.append(StringBuilderCache.release(sb6));
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                longPressLayout2.setContentDescription(string);
                super.sendAccessibilityEvent(host, i2);
            }
        });
    }
}
