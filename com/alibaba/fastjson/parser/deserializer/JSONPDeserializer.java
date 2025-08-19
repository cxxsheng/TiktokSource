package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Type;

/* loaded from: classes49.dex */
public class JSONPDeserializer implements ObjectDeserializer {
    public static final JSONPDeserializer instance = new JSONPDeserializer();

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.alibaba.fastjson.JSONPObject] */
    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        int i;
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.getLexer();
        String strScanSymbolUnQuoted = jSONLexerBase.scanSymbolUnQuoted(defaultJSONParser.getSymbolTable());
        jSONLexerBase.nextToken();
        int i2 = jSONLexerBase.token();
        if (i2 == 25) {
            String strScanSymbolUnQuoted2 = jSONLexerBase.scanSymbolUnQuoted(defaultJSONParser.getSymbolTable());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strScanSymbolUnQuoted);
            sb.append(".");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(strScanSymbolUnQuoted2);
            strScanSymbolUnQuoted = StringBuilderCache.release(sb2);
            jSONLexerBase.nextToken();
            i2 = jSONLexerBase.token();
        }
        ?? r2 = (T) new JSONPObject(strScanSymbolUnQuoted);
        if (i2 == 10) {
            jSONLexerBase.nextToken();
            while (true) {
                r2.addParameter(defaultJSONParser.parse());
                i = jSONLexerBase.token();
                if (i != 16) {
                    break;
                }
                jSONLexerBase.nextToken();
            }
            if (i == 11) {
                jSONLexerBase.nextToken();
                if (jSONLexerBase.token() == 24) {
                    jSONLexerBase.nextToken();
                }
                return r2;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("illegal jsonp : ");
            sb3.append(jSONLexerBase.info());
            throw new JSONException(StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("illegal jsonp : ");
        sb4.append(jSONLexerBase.info());
        throw new JSONException(StringBuilderCache.release(sb4));
    }
}
