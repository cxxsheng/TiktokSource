package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import com.bytedance.memoryx.StringBuilderCache;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

/* loaded from: classes49.dex */
public class FastJsonRedisSerializer implements RedisSerializer {
    public FastJsonConfig fastJsonConfig = new FastJsonConfig();
    public Class<T> type;

    public FastJsonConfig getFastJsonConfig() {
        return this.fastJsonConfig;
    }

    public void setFastJsonConfig(FastJsonConfig fastJsonConfig) {
        this.fastJsonConfig = fastJsonConfig;
    }

    public FastJsonRedisSerializer(Class<T> cls) {
        this.type = cls;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object] */
    public T deserialize(byte[] bArr) throws SerializationException {
        if (bArr != null && bArr.length != 0) {
            try {
                return JSON.parseObject(bArr, this.fastJsonConfig.getCharset(), this.type, this.fastJsonConfig.getParserConfig(), this.fastJsonConfig.getParseProcess(), JSON.DEFAULT_PARSER_FEATURE, this.fastJsonConfig.getFeatures());
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not deserialize: ");
                sb.append(e.getMessage());
                throw new SerializationException(StringBuilderCache.release(sb), e);
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.springframework.data.redis.serializer.SerializationException */
    public byte[] serialize(T t2) throws SerializationException {
        if (t2 == 0) {
            return new byte[0];
        }
        try {
            return JSON.toJSONBytes(this.fastJsonConfig.getCharset(), t2, this.fastJsonConfig.getSerializeConfig(), this.fastJsonConfig.getSerializeFilters(), this.fastJsonConfig.getDateFormat(), JSON.DEFAULT_GENERATE_FEATURE, this.fastJsonConfig.getSerializerFeatures());
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not serialize: ");
            sb.append(e.getMessage());
            throw new SerializationException(StringBuilderCache.release(sb), e);
        }
    }
}
