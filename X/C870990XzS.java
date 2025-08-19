package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIaaIapMusicTimeFixSettings;
import com.ss.ugc.aweme.PreviewConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870990XzS {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public LinearLayout LIZ;
    public DuxTextView LIZIZ;
    public View LIZJ;
    public Function1<? super Integer, Unit> LIZLLL;
    public MusicTimeView LJ;
    public Aweme LJFF;
    public boolean LJI;
    public boolean LJII;

    public final void LIZLLL() {
        Long lValueOf;
        PreviewConfig previewConfigLIZIZ;
        this.LJII = false;
        if (this.LJI) {
            Aweme aweme = this.LJFF;
            if (aweme != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme)) != null) {
                lValueOf = Long.valueOf(previewConfigLIZIZ.endTime);
            } else {
                lValueOf = null;
            }
            LJFF(lValueOf);
        }
        LIZJ();
    }

    public final void LIZJ() {
        String desc;
        RelativeLayout.LayoutParams layoutParams;
        MusicTimeView musicTimeView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hidePreviewUI ");
        Aweme aweme = this.LJFF;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        Log.d("SearchPaymentPreviewHelper", StringBuilderCache.release(sb));
        LinearLayout linearLayout = this.LIZ;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        Function1<? super Integer, Unit> function1 = this.LIZLLL;
        if (function1 != null) {
            function1.invoke(0);
        }
        if (SearchIaaIapMusicTimeFixSettings.LIZ() && (musicTimeView = this.LJ) != null) {
            musicTimeView.setVisibility(8);
        }
        MusicTimeView musicTimeView2 = this.LJ;
        if (musicTimeView2 != null) {
            layoutParams2 = musicTimeView2.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.removeRule(21);
            layoutParams.addRule(0, R.id.oe4);
            layoutParams.setMarginEnd(0);
        }
    }

    public final void LJFF(Long l) {
        String string;
        if (l != null) {
            long jLongValue = l.longValue();
            DuxTextView duxTextView = this.LIZIZ;
            if (duxTextView != null) {
                Context context = duxTextView.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f117956, C0QY6.LIZ((int) jLongValue));
                } else {
                    string = null;
                }
                duxTextView.setText(string);
            }
        }
    }

    public final void LIZ(Aweme aweme) {
        String nickname;
        PreviewConfig previewConfigLIZIZ;
        User author;
        this.LJFF = aweme;
        LinearLayout linearLayout = this.LIZ;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        DuxTextView duxTextView = this.LIZIZ;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        this.LJII = false;
        this.LJI = C0Y4Z.LJ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name: ");
        Long lValueOf = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" previewEnable: ");
        sb.append(this.LJI);
        Log.d("SearchPaymentPreviewHelper", StringBuilderCache.release(sb));
        if (this.LJI) {
            if (aweme != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme)) != null) {
                lValueOf = Long.valueOf(previewConfigLIZIZ.endTime);
            }
            LJFF(lValueOf);
            DuxTextView duxTextView2 = this.LIZIZ;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            View view = this.LIZJ;
            if (view != null) {
                view.setVisibility(8);
            }
            Function1<? super Integer, Unit> function1 = this.LIZLLL;
            if (function1 != null) {
                function1.invoke(0);
            }
        }
    }

    public final void LIZIZ(Aweme aweme, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            DuxTextView duxTextView = this.LIZIZ;
            if (duxTextView != null) {
                C0YN2.LJIIJ(duxTextView, 4, true, true, true, true);
            }
        } else {
            DuxTextView duxTextView2 = this.LIZIZ;
            if (duxTextView2 != null) {
                C0YN2.LJIIJ(duxTextView2, 4, false, true, true, false);
            }
        }
        LIZ(aweme);
    }

    public final void LJ(long j, Function1<? super Boolean, Unit> function1) {
        Long lValueOf;
        PreviewConfig previewConfigLIZIZ;
        String desc;
        RelativeLayout.LayoutParams layoutParams;
        MusicTimeView musicTimeView;
        String string;
        PreviewConfig previewConfigLIZIZ2;
        if (this.LJI) {
            Long lValueOf2 = Long.valueOf(j);
            Aweme aweme = this.LJFF;
            Long lValueOf3 = null;
            ViewGroup.LayoutParams layoutParams2 = null;
            lValueOf3 = null;
            if (aweme != null && (previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme)) != null) {
                lValueOf = Long.valueOf(previewConfigLIZIZ2.endTime);
            } else {
                lValueOf = null;
            }
            if (lValueOf2 != null && lValueOf != null && lValueOf2.compareTo(lValueOf) >= 0) {
                if (!this.LJII) {
                    this.LJII = true;
                    boolean zLIZ = SearchPaymentSegmentDistribute.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preview end. pause video ");
                    sb.append(zLIZ);
                    Log.d("SearchPaymentPreviewHelper", StringBuilderCache.release(sb));
                    DuxTextView duxTextView = this.LIZIZ;
                    if (duxTextView != null) {
                        Context context = duxTextView.getContext();
                        if (context != null) {
                            string = context.getString(R.string.__res_0x7f117958);
                        } else {
                            string = null;
                        }
                        duxTextView.setText(string);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showPreviewUI ");
                    Aweme aweme2 = this.LJFF;
                    if (aweme2 != null) {
                        desc = aweme2.getDesc();
                    } else {
                        desc = null;
                    }
                    sb2.append(desc);
                    Log.d("SearchPaymentPreviewHelper", StringBuilderCache.release(sb2));
                    LinearLayout linearLayout = this.LIZ;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                    Function1<? super Integer, Unit> function12 = this.LIZLLL;
                    if (function12 != null) {
                        function12.invoke(8);
                    }
                    if (SearchIaaIapMusicTimeFixSettings.LIZ() && (musicTimeView = this.LJ) != null) {
                        musicTimeView.setVisibility(8);
                    }
                    MusicTimeView musicTimeView2 = this.LJ;
                    if (musicTimeView2 != null) {
                        layoutParams2 = musicTimeView2.getLayoutParams();
                    }
                    if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.removeRule(0);
                        layoutParams.addRule(21);
                        layoutParams.setMarginEnd((int) C085A.LIZIZ(8));
                    }
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(zLIZ));
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.LJII) {
                this.LJII = false;
                LIZJ();
            }
            Aweme aweme3 = this.LJFF;
            if (aweme3 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme3)) != null) {
                lValueOf3 = Long.valueOf(previewConfigLIZIZ.endTime - j);
            }
            LJFF(lValueOf3);
        }
    }
}
