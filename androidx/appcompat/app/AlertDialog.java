package androidx.appcompat.app;

import X.C2360911HNe;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;

/* loaded from: classes48.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {
    public final AlertController mAlert;

    public static class Builder {
        public final C2360911HNe P;
        public final int mTheme;

        public Context getContext() {
            return this.P.LIZ;
        }

        public AlertDialog show() {
            AlertDialog alertDialogCreate = create();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
            return alertDialogCreate;
        }

        public AlertDialog create() {
            final int i;
            ListAdapter simpleCursorAdapter;
            AlertDialog alertDialog = new AlertDialog(this.P.LIZ, this.mTheme);
            final C2360911HNe c2360911HNe = this.P;
            final AlertController alertController = alertDialog.mAlert;
            View view = c2360911HNe.LJFF;
            if (view != null) {
                alertController.LJJIJ = view;
            } else {
                CharSequence charSequence = c2360911HNe.LJ;
                if (charSequence != null) {
                    alertController.LJ = charSequence;
                    TextView textView = alertController.LJJIIZ;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = c2360911HNe.LIZLLL;
                if (drawable != null) {
                    alertController.LJJIIJ = drawable;
                    alertController.LJJIII = 0;
                    ImageView imageView = alertController.LJJIIJZLJL;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.LJJIIJZLJL.setImageDrawable(drawable);
                    }
                }
                int i2 = c2360911HNe.LIZJ;
                if (i2 != 0) {
                    alertController.LJ(i2);
                }
            }
            CharSequence charSequence2 = c2360911HNe.LJI;
            if (charSequence2 != null) {
                alertController.LJFF = charSequence2;
                TextView textView2 = alertController.LJJIIZI;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = c2360911HNe.LJII;
            if (charSequence3 != null || c2360911HNe.LJIIIIZZ != null) {
                alertController.LIZLLL(-1, charSequence3, c2360911HNe.LJIIIZ, null, c2360911HNe.LJIIIIZZ);
            }
            CharSequence charSequence4 = c2360911HNe.LJIIJ;
            if (charSequence4 != null || c2360911HNe.LJIIJJI != null) {
                alertController.LIZLLL(-2, charSequence4, c2360911HNe.LJIIL, null, c2360911HNe.LJIIJJI);
            }
            CharSequence charSequence5 = c2360911HNe.LJIILIIL;
            if (charSequence5 != null || c2360911HNe.LJIILJJIL != null) {
                alertController.LIZLLL(-3, charSequence5, c2360911HNe.LJIILL, null, c2360911HNe.LJIILJJIL);
            }
            if (c2360911HNe.LJIJJ != null || c2360911HNe.LJJIJIL != null || c2360911HNe.LJIJJLI != null) {
                final AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) c2360911HNe.LIZIZ.inflate(alertController.LJJIJLIJ, (ViewGroup) null);
                if (c2360911HNe.LJJIIZI) {
                    if (c2360911HNe.LJJIJIL == null) {
                        final Context context = c2360911HNe.LIZ;
                        final int i3 = alertController.LJJIL;
                        final CharSequence[] charSequenceArr = c2360911HNe.LJIJJ;
                        simpleCursorAdapter = new ArrayAdapter<CharSequence>(context, i3, charSequenceArr) { // from class: X.0WVh
                            @Override // android.widget.ArrayAdapter, android.widget.Adapter
                            public final View getView(int i4, View view2, ViewGroup viewGroup) {
                                View view3 = super.getView(i4, view2, viewGroup);
                                boolean[] zArr = c2360911HNe.LJJIIZ;
                                if (zArr != null && zArr[i4]) {
                                    recycleListView.setItemChecked(i4, true);
                                }
                                return view3;
                            }
                        };
                    } else {
                        final Context context2 = c2360911HNe.LIZ;
                        final Cursor cursor = c2360911HNe.LJJIJIL;
                        simpleCursorAdapter = new CursorAdapter(context2, cursor, recycleListView, alertController) { // from class: X.0WVf
                            public final int a;
                            public final int b;
                            public final /* synthetic */ AlertController.RecycleListView c;
                            public final /* synthetic */ AlertController d;

                            @Override // android.widget.CursorAdapter
                            public final View newView(Context context3, Cursor cursor2, ViewGroup viewGroup) {
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.e.LIZIZ, this.d.LJJIL, viewGroup, false);
                            }

                            @Override // android.widget.CursorAdapter
                            public final void bindView(View view2, Context context3, Cursor cursor2) {
                                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.text1)).setText(cursor2.getString(this.a));
                                AlertController.RecycleListView recycleListView2 = this.c;
                                int position = cursor2.getPosition();
                                boolean z = true;
                                if (cursor2.getInt(this.b) != 1) {
                                    z = false;
                                }
                                recycleListView2.setItemChecked(position, z);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context2, cursor, false);
                                this.c = recycleListView;
                                this.d = alertController;
                                Cursor cursor2 = getCursor();
                                this.a = cursor2.getColumnIndexOrThrow(this.e.LJJIJL);
                                this.b = cursor2.getColumnIndexOrThrow(this.e.LJJIJLIJ);
                            }
                        };
                    }
                } else {
                    if (c2360911HNe.LJJIJ) {
                        i = alertController.LJJIZ;
                    } else {
                        i = alertController.LJJJ;
                    }
                    if (c2360911HNe.LJJIJIL != null) {
                        simpleCursorAdapter = new SimpleCursorAdapter(c2360911HNe.LIZ, i, c2360911HNe.LJJIJIL, new String[]{c2360911HNe.LJJIJL}, new int[]{R.id.text1});
                    } else {
                        simpleCursorAdapter = c2360911HNe.LJIJJLI;
                        if (simpleCursorAdapter == null) {
                            final Context context3 = c2360911HNe.LIZ;
                            final CharSequence[] charSequenceArr2 = c2360911HNe.LJIJJ;
                            simpleCursorAdapter = new ArrayAdapter<CharSequence>(context3, i, charSequenceArr2) { // from class: X.0WVd
                                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                                public final long getItemId(int i4) {
                                    return i4;
                                }

                                @Override // android.widget.BaseAdapter, android.widget.Adapter
                                public final boolean hasStableIds() {
                                    return true;
                                }
                            };
                        }
                    }
                }
                alertController.LJJIJIIJI = simpleCursorAdapter;
                alertController.LJJIJIIJIL = c2360911HNe.LJJIJIIJI;
                if (c2360911HNe.LJIL != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(recycleListView, new AdapterView.OnItemClickListener() { // from class: X.0WVj
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView<?> adapterView, View view2, int i4, long j) {
                            c2360911HNe.LJIL.onClick(alertController.LIZIZ, i4);
                            if (!c2360911HNe.LJJIJ) {
                                alertController.LIZIZ.dismiss();
                            }
                        }
                    });
                } else if (c2360911HNe.LJJIJIIJIL != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(recycleListView, new AdapterView.OnItemClickListener() { // from class: X.0WVg
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView<?> adapterView, View view2, int i4, long j) {
                            boolean[] zArr = c2360911HNe.LJJIIZ;
                            if (zArr != null) {
                                zArr[i4] = recycleListView.isItemChecked(i4);
                            }
                            c2360911HNe.LJJIJIIJIL.onClick(alertController.LIZIZ, i4, recycleListView.isItemChecked(i4));
                        }
                    });
                }
                AdapterView.OnItemSelectedListener onItemSelectedListener = c2360911HNe.LJJIL;
                if (onItemSelectedListener != null) {
                    recycleListView.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (c2360911HNe.LJJIJ) {
                    recycleListView.setChoiceMode(1);
                } else if (c2360911HNe.LJJIIZI) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.LJI = recycleListView;
            }
            View view2 = c2360911HNe.LJJI;
            if (view2 != null) {
                if (c2360911HNe.LJJIIJZLJL) {
                    int i4 = c2360911HNe.LJJIFFI;
                    int i5 = c2360911HNe.LJJII;
                    int i6 = c2360911HNe.LJJIII;
                    int i7 = c2360911HNe.LJJIIJ;
                    alertController.LJII = view2;
                    alertController.LJIIIIZZ = 0;
                    alertController.LJIILIIL = true;
                    alertController.LJIIIZ = i4;
                    alertController.LJIIJ = i5;
                    alertController.LJIIJJI = i6;
                    alertController.LJIIL = i7;
                } else {
                    alertController.LJII = view2;
                    alertController.LJIIIIZZ = 0;
                    alertController.LJIILIIL = false;
                }
            } else {
                int i8 = c2360911HNe.LJJ;
                if (i8 != 0) {
                    alertController.LJII = null;
                    alertController.LJIIIIZZ = i8;
                    alertController.LJIILIIL = false;
                }
            }
            alertDialog.setCancelable(this.P.LJIILLIIL);
            if (this.P.LJIILLIIL) {
                alertDialog.setCanceledOnTouchOutside(true);
            }
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialog, this.P.LJIIZILJ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialog, this.P.LJIJ);
            DialogInterface.OnKeyListener onKeyListener = this.P.LJIJI;
            if (onKeyListener != null) {
                alertDialog.setOnKeyListener(onKeyListener);
            }
            return alertDialog;
        }

        public Builder setCancelable(boolean z) {
            this.P.LJIILLIIL = z;
            return this;
        }

        public Builder setCustomTitle(View view) {
            this.P.LJFF = view;
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            this.P.LIZLLL = drawable;
            return this;
        }

        public Builder setInverseBackgroundForced(boolean z) {
            this.P.getClass();
            return this;
        }

        public Builder setMessage(CharSequence charSequence) {
            this.P.LJI = charSequence;
            return this;
        }

        public Builder setNegativeButtonIcon(Drawable drawable) {
            this.P.LJIIJJI = drawable;
            return this;
        }

        public Builder setNeutralButtonIcon(Drawable drawable) {
            this.P.LJIILJJIL = drawable;
            return this;
        }

        public Builder setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.P.LJIIZILJ = onCancelListener;
            return this;
        }

        public Builder setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.P.LJIJ = onDismissListener;
            return this;
        }

        public Builder setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.P.LJJIL = onItemSelectedListener;
            return this;
        }

        public Builder setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
            this.P.LJIJI = onKeyListener;
            return this;
        }

        public Builder setPositiveButtonIcon(Drawable drawable) {
            this.P.LJIIIIZZ = drawable;
            return this;
        }

        public Builder setRecycleOnMeasureEnabled(boolean z) {
            this.P.getClass();
            return this;
        }

        public Builder setTitle(CharSequence charSequence) {
            this.P.LJ = charSequence;
            return this;
        }

        public Builder(Context context) {
            this(context, AlertDialog.resolveDialogTheme(context, 0));
        }

        public Builder setIcon(int i) {
            this.P.LIZJ = i;
            return this;
        }

        public Builder setMessage(int i) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJI = c2360911HNe.LIZ.getText(i);
            return this;
        }

        public Builder setTitle(int i) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJ = c2360911HNe.LIZ.getText(i);
            return this;
        }

        public Builder setView(View view) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJJI = view;
            c2360911HNe.LJJ = 0;
            c2360911HNe.LJJIIJZLJL = false;
            return this;
        }

        public Builder setIconAttribute(int i) {
            TypedValue typedValue = new TypedValue();
            this.P.LIZ.getTheme().resolveAttribute(i, typedValue, true);
            this.P.LIZJ = typedValue.resourceId;
            return this;
        }

        public Builder setView(int i) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJJI = null;
            c2360911HNe.LJJ = i;
            c2360911HNe.LJJIIJZLJL = false;
            return this;
        }

        public Builder setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIJJLI = listAdapter;
            c2360911HNe.LJIL = onClickListener;
            return this;
        }

        public Builder setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIJJ = charSequenceArr;
            c2360911HNe.LJIL = onClickListener;
            return this;
        }

        public Builder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIIJ = charSequence;
            c2360911HNe.LJIIL = onClickListener;
            return this;
        }

        public Builder setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIILIIL = charSequence;
            c2360911HNe.LJIILL = onClickListener;
            return this;
        }

        public Builder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJII = charSequence;
            c2360911HNe.LJIIIZ = onClickListener;
            return this;
        }

        public Builder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIIJ = c2360911HNe.LIZ.getText(i);
            this.P.LJIIL = onClickListener;
            return this;
        }

        public Builder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIILIIL = c2360911HNe.LIZ.getText(i);
            this.P.LJIILL = onClickListener;
            return this;
        }

        public Builder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJII = c2360911HNe.LIZ.getText(i);
            this.P.LJIIIZ = onClickListener;
            return this;
        }

        public Builder(Context context, int i) {
            this.P = new C2360911HNe(new ContextThemeWrapper(context, AlertDialog.resolveDialogTheme(context, i)));
            this.mTheme = i;
        }

        public Builder setItems(int i, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIJJ = c2360911HNe.LIZ.getResources().getTextArray(i);
            this.P.LJIL = onClickListener;
            return this;
        }

        public Builder setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJJIJIL = cursor;
            c2360911HNe.LJJIJL = str;
            c2360911HNe.LJIL = onClickListener;
            return this;
        }

        public Builder setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIJJ = charSequenceArr;
            c2360911HNe.LJJIJIIJIL = onMultiChoiceClickListener;
            c2360911HNe.LJJIIZ = zArr;
            c2360911HNe.LJJIIZI = true;
            return this;
        }

        public Builder setSingleChoiceItems(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIJJ = charSequenceArr;
            c2360911HNe.LJIL = onClickListener;
            c2360911HNe.LJJIJIIJI = i;
            c2360911HNe.LJJIJ = true;
            return this;
        }

        public Builder setMultiChoiceItems(int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIJJ = c2360911HNe.LIZ.getResources().getTextArray(i);
            C2360911HNe c2360911HNe2 = this.P;
            c2360911HNe2.LJJIJIIJIL = onMultiChoiceClickListener;
            c2360911HNe2.LJJIIZ = zArr;
            c2360911HNe2.LJJIIZI = true;
            return this;
        }

        public Builder setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIJJLI = listAdapter;
            c2360911HNe.LJIL = onClickListener;
            c2360911HNe.LJJIJIIJI = i;
            c2360911HNe.LJJIJ = true;
            return this;
        }

        public Builder setSingleChoiceItems(int i, int i2, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJIJJ = c2360911HNe.LIZ.getResources().getTextArray(i);
            C2360911HNe c2360911HNe2 = this.P;
            c2360911HNe2.LJIL = onClickListener;
            c2360911HNe2.LJJIJIIJI = i2;
            c2360911HNe2.LJJIJ = true;
            return this;
        }

        public Builder setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJJIJIL = cursor;
            c2360911HNe.LJJIJIIJIL = onMultiChoiceClickListener;
            c2360911HNe.LJJIJLIJ = str;
            c2360911HNe.LJJIJL = str2;
            c2360911HNe.LJJIIZI = true;
            return this;
        }

        public Builder setSingleChoiceItems(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJJIJIL = cursor;
            c2360911HNe.LJIL = onClickListener;
            c2360911HNe.LJJIJIIJI = i;
            c2360911HNe.LJJIJL = str;
            c2360911HNe.LJJIJ = true;
            return this;
        }

        public Builder setView(View view, int i, int i2, int i3, int i4) {
            C2360911HNe c2360911HNe = this.P;
            c2360911HNe.LJJI = view;
            c2360911HNe.LJJ = 0;
            c2360911HNe.LJJIIJZLJL = true;
            c2360911HNe.LJJIFFI = i;
            c2360911HNe.LJJII = i2;
            c2360911HNe.LJJIII = i3;
            c2360911HNe.LJJIIJ = i4;
            return this;
        }
    }

    public ListView getListView() {
        return this.mAlert.LJI;
    }

    public AlertDialog(Context context) {
        this(context, 0);
    }

    public void setButtonPanelLayoutHint(int i) {
        this.mAlert.LJJJIL = i;
    }

    public void setCustomTitle(View view) {
        this.mAlert.LJJIJ = view;
    }

    public void setIcon(int i) {
        this.mAlert.LJ(i);
    }

    public void setMessage(CharSequence charSequence) {
        AlertController alertController = this.mAlert;
        alertController.LJFF = charSequence;
        TextView textView = alertController.LJJIIZI;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.mAlert;
        alertController.LJ = charSequence;
        TextView textView = alertController.LJJIIZ;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(View view) {
        AlertController alertController = this.mAlert;
        alertController.LJII = view;
        alertController.LJIIIIZZ = 0;
        alertController.LJIILIIL = false;
    }

    public Button getButton(int i) {
        AlertController alertController = this.mAlert;
        if (i != -3) {
            if (i != -2) {
                if (i != -1) {
                    alertController.getClass();
                    return null;
                }
                return alertController.LJIILJJIL;
            }
            return alertController.LJIJ;
        }
        return alertController.LJIL;
    }

    public void setIcon(Drawable drawable) {
        AlertController alertController = this.mAlert;
        alertController.LJJIIJ = drawable;
        alertController.LJJIII = 0;
        ImageView imageView = alertController.LJJIIJZLJL;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setVisibility(0);
                alertController.LJJIIJZLJL.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIconAttribute(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        this.mAlert.LJ(typedValue.resourceId);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051 A[PHI: r12
      0x0051: PHI (r12v1 android.view.View) = (r12v0 android.view.View), (r12v10 android.view.View) binds: [B:6:0x003d, B:10:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02d1  */
    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AlertDialog.onCreate(android.os.Bundle):void");
    }

    public AlertDialog(Context context, int i) {
        super(context, resolveDialogTheme(context, i));
        this.mAlert = new AlertController(getContext(), this, getWindow());
    }

    public static int resolveDialogTheme(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(com.ss.android.ugc.aweme.R.attr.__res_0x7f040115, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.mAlert.LJJII;
        if (nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.mAlert.LJJII;
        if (nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public AlertDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, onCancelListener);
    }

    public void setButton(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.mAlert.LIZLLL(i, charSequence, onClickListener, null, null);
    }

    public void setButton(int i, CharSequence charSequence, Message message) {
        this.mAlert.LIZLLL(i, charSequence, null, message, null);
    }

    public void setButton(int i, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.mAlert.LIZLLL(i, charSequence, onClickListener, null, drawable);
    }

    public void setView(View view, int i, int i2, int i3, int i4) {
        AlertController alertController = this.mAlert;
        alertController.LJII = view;
        alertController.LJIIIIZZ = 0;
        alertController.LJIILIIL = true;
        alertController.LJIIIZ = i;
        alertController.LJIIJ = i2;
        alertController.LJIIJJI = i3;
        alertController.LJIIL = i4;
    }
}
